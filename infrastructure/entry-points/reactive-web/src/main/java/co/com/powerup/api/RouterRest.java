package co.com.powerup.api;

import co.com.powerup.api.dto.LoanApplicantionDTO;
import co.com.powerup.model.loanapplication.LoanApplication;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({

            // POST /api/v1/loan-requests
            @RouterOperation(
                    path = "/api/v1/loan-requests",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = {org.springframework.web.bind.annotation.RequestMethod.POST},
                    beanClass = Handler.class,
                    beanMethod = "registerLoanApplicantion",
                    operation = @Operation(
                            operationId = "registerLoanRequest",
                            summary = "Register a new loan request",
                            description = "Creates a loan request with status 'Pending'.",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = LoanApplicantionDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Loan request created"),
                                    @ApiResponse(responseCode = "400", description = "Invalid input")
                            }
                    )
            ),

            // GET /api/v1/loan-requests
            @RouterOperation(
                    path = "/api/v1/loan-requests",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = {org.springframework.web.bind.annotation.RequestMethod.GET},
                    beanClass = Handler.class,
                    beanMethod = "getAllLoanApplicantion",
                    operation = @Operation(
                            operationId = "getAllLoanRequests",
                            summary = "Get all loan requests",
                            description = "Retrieve all registered loan requests.",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Successful operation",
                                            content = @Content(schema = @Schema(implementation = LoanApplication.class)))
                            }
                    )
            ),

            // GET /api/v1/loan-status
            @RouterOperation(
                    path = "/api/v1/loan-status",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = {org.springframework.web.bind.annotation.RequestMethod.GET},
                    beanClass = Handler.class,
                    beanMethod = "getAllLoanStatuses",
                    operation = @Operation(
                            operationId = "getAllLoanStatuses",
                            summary = "Get all loan statuses",
                            description = "Retrieve all possible loan statuses.",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Successful operation")
                            }
                    )
            ),

            // GET /api/v1/loan-types
            @RouterOperation(
                    path = "/api/v1/loan-types",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = {org.springframework.web.bind.annotation.RequestMethod.GET},
                    beanClass = Handler.class,
                    beanMethod = "getAllLoanTypes",
                    operation = @Operation(
                            operationId = "getAllLoanTypes",
                            summary = "Get all loan types",
                            description = "Retrieve all possible loan types.",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Successful operation")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route()
                .POST("/api/v1/loan-requests", accept(MediaType.APPLICATION_JSON), handler::registerLoanApplicantion)
                .GET("/api/v1/loan-requests", handler::getAllLoanApplicantion)
                .GET("/api/v1/loan-status", handler::getAllLoanStatuses)
                .GET("/api/v1/loan-types", handler::getAllLoanTypes)
                .build();
    }
}
