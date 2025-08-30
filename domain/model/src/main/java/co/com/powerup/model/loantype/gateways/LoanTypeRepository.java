package co.com.powerup.model.loantype.gateways;

import co.com.powerup.model.loantype.LoanType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface LoanTypeRepository {
    Mono<LoanType> findById(int id);
    Flux<LoanType> findAll();
}
