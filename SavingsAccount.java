public class SavingsAccount implements BankAccount {
    private String accountNumber;
    private String accountName;
    private double balance;
    
    public SavingsAccount(String accountNumber, String accountName, double balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
    }
    
    @Override
    public String showAccountType() {
        return "Savings Account";
    }
    
    @Override
    public double getInterestRate() {
        return 0.01;
    }
    
    @Override
    public double getBalance() {
        return balance;
    }
    
    @Override
    public double computeBalanceWithInterest() {
        return balance + (balance * getInterestRate());
    }
    
    @Override
    public String showBenefits() {
        return "Standard Savings Account";
    }
    
    @Override
    public String showInfo() {
        return "Account number: " + accountNumber + "\n" +
               "Account name: " + accountName + "\n" +
               "Balance: " + balance;
    }
}
