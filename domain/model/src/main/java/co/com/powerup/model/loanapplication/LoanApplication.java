package co.com.powerup.model.loanapplication;
import co.com.powerup.model.loanstatus.LoanStatus;
import co.com.powerup.model.loantype.LoanType;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanApplication {
    private String id;
    private String documentId;
    private Double amount;
    private Integer term; // months
    private Integer statusId;;
    private Integer loanTypeId;
    private LocalDateTime createdAt;
}
