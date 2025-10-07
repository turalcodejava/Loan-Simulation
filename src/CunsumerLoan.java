import java.math.BigDecimal;
import java.math.RoundingMode;

public class CunsumerLoan extends Loan{
    public CunsumerLoan(double amount, double interestRate, int duration) {
        super(amount, interestRate, duration);
    }

    @Override
    public BigDecimal calculatePayment() {
        BigDecimal totalAmount = super.calculatePayment();
        return totalAmount;
    }
}
