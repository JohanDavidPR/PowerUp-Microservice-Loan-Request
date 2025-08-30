package co.com.powerup.usecase.exception;

public class LoanStatusNotFoundException extends RuntimeException {
    public LoanStatusNotFoundException(int id) {
        super("Loan status with id " + id + " not found");
    }
}
