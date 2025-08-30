package co.com.powerup.r2dbc.exception;

public class LoanStatusNotFoundException extends RuntimeException {
    public LoanStatusNotFoundException(int id) {
        super("Loan status with id " + id + " not found");
    }
}
