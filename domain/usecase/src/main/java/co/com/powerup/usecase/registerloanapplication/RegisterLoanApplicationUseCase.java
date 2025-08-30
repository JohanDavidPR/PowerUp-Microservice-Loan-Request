package co.com.powerup.usecase.registerloanapplication;

import co.com.powerup.model.loanapplication.LoanApplication;
import co.com.powerup.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.powerup.model.loanstatus.LoanStatus;
import co.com.powerup.model.loanstatus.gateways.LoanStatusRepository;
import co.com.powerup.model.loantype.LoanType;
import co.com.powerup.model.loantype.gateways.LoanTypeRepository;
import co.com.powerup.usecase.exception.LoanStatusNotFoundException;
import co.com.powerup.usecase.exception.LoanTypeNotFoundException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class RegisterLoanApplicationUseCase {
    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final LoanStatusRepository loanStatusRepository;

    private static final int PENDING_REVIEW = 1;

    public Mono<LoanApplication> register(LoanApplication req) {
        return validate(req)
                .then(
                        loanTypeRepository.findById(req.getLoanTypeId())
                                .switchIfEmpty(Mono.error(new LoanTypeNotFoundException(req.getLoanTypeId())))
                                .flatMap(type ->
                                        loanStatusRepository.findById(PENDING_REVIEW)
                                                .switchIfEmpty(Mono.error(new LoanStatusNotFoundException(PENDING_REVIEW)))
                                                .map(status -> buildApplication(req, type, status))
                                )
                                .flatMap(loanApplicationRepository::save)
                );
    }

    private LoanApplication buildApplication(LoanApplication req, LoanType type, LoanStatus status) {
        req.setLoanTypeId(type.getId());
        req.setStatusId(status.getId());
        req.setId(UUID.randomUUID().toString());
        req.setCreatedAt(LocalDateTime.now());
        return req;
    }

    private Mono<Void> validate(LoanApplication r) {
        if (r.getDocumentId() == null || r.getDocumentId().isBlank())
            return Mono.error(new IllegalArgumentException("documentId is required"));
        if (r.getAmount() == null || r.getAmount() <= 0)
            return Mono.error(new IllegalArgumentException("amount must be > 0"));
        if (r.getTerm() == null || r.getTerm() <= 0)
            return Mono.error(new IllegalArgumentException("term must be > 0"));
        if (r.getLoanTypeId() == null)
            return Mono.error(new IllegalArgumentException("loanTypeId is required"));
        return Mono.empty();
    }
}

