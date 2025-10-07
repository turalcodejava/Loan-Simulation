import java.math.BigDecimal;

public class BusinessLoan extends  Loan{
    public BusinessLoan(double amount, double interestRate, int duration) {
        super(amount, interestRate, duration);
    }

    // 1 faiz comission


    @Override
    public BigDecimal calculatePayment() {
        BigDecimal total = super.calculatePayment();
        BigDecimal comission = total.multiply(BigDecimal.valueOf(0.01));
        BigDecimal totalAmount = total.add(comission);
        return totalAmount;
    }
}
