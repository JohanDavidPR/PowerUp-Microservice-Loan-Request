package co.com.powerup.r2dbc.repositories;

import co.com.powerup.r2dbc.entity.LoanStatusEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface LoanStatusReactiveRepository extends
        ReactiveCrudRepository<LoanStatusEntity, Integer>,
        ReactiveQueryByExampleExecutor<LoanStatusEntity> {

}
