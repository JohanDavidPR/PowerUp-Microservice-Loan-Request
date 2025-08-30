package co.com.powerup.r2dbc.entity;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name = "loan_application")
@Data
public class LoanApplicationEntity {
    @Id private String id;
    @Column("document_id") private String documentId;
    @Column("amount") private BigDecimal amount;
    @Column("term") private Integer term;
    @Column("status_id") private Integer statusId;
    @Column("loan_type_id") private Integer loanTypeId;
    @Column("created_at") private LocalDateTime createdAt;
}
