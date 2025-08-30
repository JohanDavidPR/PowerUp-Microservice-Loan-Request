package co.com.powerup.usecase.getloanapplications;

import co.com.powerup.model.loanapplication.LoanApplication;
import co.com.powerup.model.loanapplication.gateways.LoanApplicationRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetLoanApplicationsUseCase {
    private final LoanApplicationRepository repo;
    public Flux<LoanApplication> getAll() { return repo.findAll(); }
}
