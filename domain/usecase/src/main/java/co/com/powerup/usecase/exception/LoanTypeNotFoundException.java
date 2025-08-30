package co.com.powerup.usecase.exception;

public class LoanTypeNotFoundException extends RuntimeException {
    public LoanTypeNotFoundException(int id) {
        super("Loan type with id " + id + " not found");
    }
}
