package co.com.powerup.r2dbc.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table(name = "loan_type")
public class LoanTypeEntity {
    @Id
    private Integer id;
    private String description;
}