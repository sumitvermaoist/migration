package gov.upsc.post.migration.configuration;

import gov.upsc.post.migration.CDHramFulcomRepository;
import gov.upsc.post.migration.entity.CDHramFulcomEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

public class CDHramFulcomWriter implements ItemWriter<CDHramFulcomEntity> {

    private static final Logger logger = LoggerFactory.getLogger(CDHramFulcomWriter.class);

    @Autowired
    private CDHramFulcomRepository repository;

    @Override
    public void write(Chunk<? extends CDHramFulcomEntity> chunk) {
        repository.saveAll(chunk.getItems());
    }
}
