package gov.upsc.post.migration.configuration;

import gov.upsc.post.migration.entity.CDHramFulcomEntity;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class BatchConfig {

    private final DataSource appDataSource; // Postgres

    public BatchConfig( DataSource appDataSource) {
        this.appDataSource = appDataSource;
    }

    @Bean
    public JdbcCursorItemReader<CDHramFulcomEntity> reader() {
        return new JdbcCursorItemReaderBuilder<CDHramFulcomEntity>()
                .dataSource(appDataSource)   // business data comes from h2
                .sql("SELECT id FROM USER_DET")
                .rowMapper(new BeanPropertyRowMapper<>(CDHramFulcomEntity.class))
                .name("myReader")
                .build();
    }

    @Bean
    public ItemProcessor<CDHramFulcomEntity, CDHramFulcomEntity> processor(){
        return new CDHramFulcomProcessor();
    }

    @Bean
    public ItemWriter<CDHramFulcomEntity> itemWriter(){
        return new CDHramFulcomWriter();
    }

    @Bean
    public Step step1(JobRepository jobRepository,  PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .<CDHramFulcomEntity, CDHramFulcomEntity>chunk(1, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(itemWriter())
                .build();
    }

    @Bean
    public Job job(JobRepository jobRepository, Step step1) {
        return new JobBuilder("myJob", jobRepository)
                .start(step1)
                .build();
    }
}
