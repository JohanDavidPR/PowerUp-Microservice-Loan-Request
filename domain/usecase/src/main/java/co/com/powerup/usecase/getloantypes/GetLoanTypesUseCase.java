package co.com.powerup.usecase.getloantypes;

import co.com.powerup.model.loantype.LoanType;
import co.com.powerup.model.loantype.gateways.LoanTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetLoanTypesUseCase {
    private final LoanTypeRepository repo;
    public Flux<LoanType> getAll() { return repo.findAll(); }
}
