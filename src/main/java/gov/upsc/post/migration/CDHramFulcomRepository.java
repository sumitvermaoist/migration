package gov.upsc.post.migration;

import gov.upsc.post.migration.entity.CDHramFulcomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CDHramFulcomRepository extends JpaRepository<CDHramFulcomEntity,Long> {
}
