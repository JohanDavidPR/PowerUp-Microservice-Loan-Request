package co.com.powerup.r2dbc.exception;

public class LoanTypeNotFoundException extends RuntimeException {
    public LoanTypeNotFoundException(int id) {
        super("Loan type with id " + id + " not found");
    }
}
