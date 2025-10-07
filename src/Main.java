//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static {
        System.out.println("Bank Loan System initialized");
    }
    public static void main(String[] args) {

        CunsumerLoan loan = new CunsumerLoan(1000, 10,2);
        BusinessLoan businessLoan = new BusinessLoan(1000, 10,2);

        System.out.println(loan.calculatePayment());
        System.out.println(businessLoan.calculatePayment());

    }
}