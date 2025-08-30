package co.com.powerup.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicantionDTO {
    private String id;
    private String documentId;
    private BigDecimal amount;
    private Integer term;
    private Integer statusId;
    private Integer loanTypeId;
    private LocalDateTime createdAt;
}