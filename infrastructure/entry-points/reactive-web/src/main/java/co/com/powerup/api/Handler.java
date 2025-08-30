package co.com.powerup.api;

import co.com.powerup.api.dto.LoanApplicantionDTO;
import co.com.powerup.api.dto.LoanStatusDTO;
import co.com.powerup.api.dto.LoanTypeDTO;
import co.com.powerup.model.loanapplication.LoanApplication;
import co.com.powerup.model.loanstatus.LoanStatus;
import co.com.powerup.model.loantype.LoanType;
import co.com.powerup.usecase.getloanapplications.GetLoanApplicationsUseCase;
import co.com.powerup.usecase.getloanstatus.GetLoanStatusUseCase;
import co.com.powerup.usecase.getloantypes.GetLoanTypesUseCase;
import co.com.powerup.usecase.registerloanapplication.RegisterLoanApplicationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import org.reactivecommons.utils.ObjectMapper;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class Handler {

    private final RegisterLoanApplicationUseCase registerLoanRequestUseCase;
    private final GetLoanApplicationsUseCase getLoanApplicationsUseCase;
    private final GetLoanStatusUseCase getLoanStatusUseCase;
    private final GetLoanTypesUseCase getLoanTypesUseCase;
    private final ObjectMapper mapper;

    // POST /api/v1/solicitud
    public Mono<ServerResponse> registerLoanApplicantion(ServerRequest request) {
        return request.bodyToMono(LoanApplicantionDTO.class)
                .flatMap(dto -> {
                    LoanApplication loanRequest = LoanApplication.builder()
                            .documentId(dto.getDocumentId())
                            .amount(dto.getAmount().doubleValue())
                            .term(dto.getTerm())
                            .loanTypeId(dto.getLoanTypeId())
                            .statusId(1)
                            .build();
                    return registerLoanRequestUseCase.register(loanRequest);
                })
                .then(ServerResponse.status(HttpStatus.CREATED).build());
    }

    // GET /api/v1/solicitudes
    public Mono<ServerResponse> getAllLoanApplicantion(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getLoanApplicationsUseCase.getAll()
                        .map(domain -> mapper.map(domain, LoanApplicantionDTO.class)), LoanApplicantionDTO.class);
    }

    // GET /api/v1/estados
    public Mono<ServerResponse> getAllLoanStatuses(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getLoanStatusUseCase.getAll()
                        .map(domain -> mapper.map(domain, LoanStatusDTO.class)), LoanStatusDTO.class);
    }

    // GET /api/v1/tipos
    public Mono<ServerResponse> getAllLoanTypes(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getLoanTypesUseCase.getAll()
                        .map(domain -> mapper.map(domain, LoanTypeDTO.class)), LoanTypeDTO.class);
    }
}
