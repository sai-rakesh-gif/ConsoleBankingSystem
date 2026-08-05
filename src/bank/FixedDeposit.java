package bank;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FixedDeposit implements Serializable {

    private double principal;
    private double interestRate;
    private int tenureMonths;

    private LocalDate startDate;
    private LocalDate maturityDate;
    private double maturityAmount;

    public FixedDeposit(double principal, double interestRate, int tenureMonths, String startDateStr) {

        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        this.startDate = LocalDate.parse(startDateStr, fmt);

        this.maturityDate = startDate.plusMonths(tenureMonths);

        calculateMaturity();
    }

    private void calculateMaturity() {
        this.maturityAmount =
                principal + (principal * interestRate * tenureMonths) / (12 * 100);
    }

    public void display() {

        System.out.println("==========================================");
        System.out.println("FIXED DEPOSIT DETAILS");
        System.out.println("Principal       : " + principal);
        System.out.println("Interest Rate   : " + interestRate + "%");
        System.out.println("Tenure Months   : " + tenureMonths);
        System.out.println("Start Date      : " + startDate);
        System.out.println("Maturity Date   : " + maturityDate);
        System.out.println("Maturity Amount : " + maturityAmount);
        System.out.println("==========================================");
    }
}