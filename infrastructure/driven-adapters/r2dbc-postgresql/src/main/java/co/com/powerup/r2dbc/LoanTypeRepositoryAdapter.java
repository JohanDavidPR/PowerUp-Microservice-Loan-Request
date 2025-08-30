package co.com.powerup.r2dbc;

import co.com.powerup.model.loantype.LoanType;
import co.com.powerup.model.loantype.gateways.LoanTypeRepository;
import co.com.powerup.r2dbc.entity.LoanTypeEntity;
import co.com.powerup.r2dbc.exception.LoanTypeNotFoundException;
import co.com.powerup.r2dbc.helper.ReactiveAdapterOperations;
import co.com.powerup.r2dbc.repositories.LoanTypeReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class LoanTypeRepositoryAdapter extends ReactiveAdapterOperations<
        LoanType,
        LoanTypeEntity,
        Integer,
        LoanTypeReactiveRepository
        > implements LoanTypeRepository {

    public LoanTypeRepositoryAdapter(LoanTypeReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanType.class));
    }

    @Override
    public Mono<LoanType> findById(int id) {
        return super.repository.findById(id)
                .map(this::toEntity)
                .switchIfEmpty(Mono.error(new LoanTypeNotFoundException(id)));
    }
}
