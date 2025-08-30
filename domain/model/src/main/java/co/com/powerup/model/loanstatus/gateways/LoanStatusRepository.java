package co.com.powerup.model.loanstatus.gateways;

import co.com.powerup.model.loanstatus.LoanStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LoanStatusRepository {
    Mono<LoanStatus> findById(int id);
    Flux<LoanStatus> findAll();
}
