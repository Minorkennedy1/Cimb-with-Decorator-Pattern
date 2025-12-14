public class GSave extends BankAccountDecorator {
    
    public GSave(BankAccount bankAccount) {
        super(bankAccount);
    }
    
    @Override
    public String showAccountType() {
        return "GSave";
    }
    
    @Override
    public double getInterestRate() {
        return 0.025;
    }
    
    @Override
    public double computeBalanceWithInterest() {
        return getBalance() + (getBalance() * getInterestRate());
    }
    
    @Override
    public String showBenefits() {
        return "Standard Savings Account, GCash Transfer";
    }
}
