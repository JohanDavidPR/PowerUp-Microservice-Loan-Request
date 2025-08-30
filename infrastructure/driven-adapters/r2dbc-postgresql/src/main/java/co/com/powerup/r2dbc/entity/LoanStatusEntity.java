package co.com.powerup.r2dbc.entity;

import org.springframework.data.annotation.Id;
import lombok.Data;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "loan_status")
public class LoanStatusEntity {
    @Id
    private Integer id;
    private String description;
}