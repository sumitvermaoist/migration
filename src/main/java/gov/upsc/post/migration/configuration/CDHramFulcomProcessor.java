package gov.upsc.post.migration.configuration;

import gov.upsc.post.migration.entity.CDHramFulcomEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class CDHramFulcomProcessor implements ItemProcessor<CDHramFulcomEntity,CDHramFulcomEntity> {
    private static final Logger logger = LoggerFactory.getLogger(CDHramFulcomProcessor.class);

    @Override
    public CDHramFulcomEntity process(CDHramFulcomEntity item) throws Exception {
        final String methodName = "process() : ";
        logger.info(methodName + "called");
        logger.info(methodName + item);

        return item;
    }
}
