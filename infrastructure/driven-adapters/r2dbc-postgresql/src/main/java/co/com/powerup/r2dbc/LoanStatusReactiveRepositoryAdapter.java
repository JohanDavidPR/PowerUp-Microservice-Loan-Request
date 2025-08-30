package co.com.powerup.r2dbc;

import co.com.powerup.model.loanstatus.LoanStatus;
import co.com.powerup.model.loanstatus.gateways.LoanStatusRepository;
import co.com.powerup.r2dbc.entity.LoanStatusEntity;
import co.com.powerup.r2dbc.helper.ReactiveAdapterOperations;
import co.com.powerup.r2dbc.repositories.LoanStatusReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class LoanStatusReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        LoanStatus,
        LoanStatusEntity,
        Integer,
        LoanStatusReactiveRepository
        > implements LoanStatusRepository {

    public LoanStatusReactiveRepositoryAdapter(LoanStatusReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanStatus.class));
    }

    @Override
    public Mono<LoanStatus> findById(int id) {
        return super.repository.findById(id)
                .map(this::toEntity)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Status with id " + id + " not found")));
    }
}
