import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Loan {

    {
        System.out.println("Loan created");
    }

    private double amount;
    private double interestRate;
    private int duration;

    Scanner sc = new Scanner(System.in);

    public Loan(double amount, double interestRate, int duration) {
        this.amount = amount;
        this.interestRate = interestRate;
        this.duration = duration;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDuration() {
        return duration;
    }


    @Override
    public String toString() {
        return "Loan{" +
                "amount=" + amount +
                ", interestRate=" + interestRate +
                ", duration=" + duration +
                '}';
    }

    public BigDecimal calculatePayment() {
        double totalAmount = amount * Math.pow(1+(interestRate/100), duration);
        return BigDecimal.valueOf(totalAmount).setScale(2, RoundingMode.HALF_UP);
    }
}
