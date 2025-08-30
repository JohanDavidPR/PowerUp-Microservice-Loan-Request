package co.com.powerup.usecase.getloanstatus;

import co.com.powerup.model.loanstatus.LoanStatus;
import co.com.powerup.model.loanstatus.gateways.LoanStatusRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetLoanStatusUseCase {
    private final LoanStatusRepository repo;
    public Flux<LoanStatus> getAll() { return repo.findAll(); }
}
