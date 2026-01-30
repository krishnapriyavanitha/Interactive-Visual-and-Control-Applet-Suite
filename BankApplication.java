package com.bank.finance;

/* ================================
   Interface: InterestRate
   ================================ */
interface InterestRate {
    double calculateMonthlyInterest(double balance);
}

/* ================================
   Savings Account
   ================================ */
class SavingsAccount implements InterestRate {

    private static final double RATE = 0.04; // 4% annual

    @Override
    public double calculateMonthlyInterest(double balance) {
        return (balance * RATE) / 12;
    }
}

/* ================================
   Current Account
   ================================ */
class CurrentAccount implements InterestRate {

    private static final double RATE = 0.01; // 1% annual

    @Override
    public double calculateMonthlyInterest(double balance) {
        return (balance * RATE) / 12;
    }
}

/* ================================
   Loan Account
   ================================ */
class LoanAccount implements InterestRate {

    private static final double RATE = 0.08; // 8% annual

    @Override
    public double calculateMonthlyInterest(double balance) {
        return (balance * RATE) / 12;
    }
}

/* ================================
   Main Class
   ================================ */
public class BankApplication {

    public static void main(String[] args) {

        double balance = 100000;

        InterestRate savings = new SavingsAccount();
        InterestRate current = new CurrentAccount();
        InterestRate loan = new LoanAccount();

        System.out.println("Savings Account Monthly Interest: " +
                savings.calculateMonthlyInterest(balance));

        System.out.println("Current Account Monthly Interest: " +
                current.calculateMonthlyInterest(balance));

        System.out.println("Loan Account Monthly Interest Charged: " +
                loan.calculateMonthlyInterest(balance));
    }
}
