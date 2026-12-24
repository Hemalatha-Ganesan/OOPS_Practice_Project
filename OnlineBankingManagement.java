abstract class BankAccount 
{
    private int accountNum;
    private String accountHolder;
    private double balance;
    
    BankAccount(int accountNum,String accountHolder, double balance)
    {
        if(accountNum <= 0)
        {
            throw new IllegalArgumentException("Invalid Account Number.");
        }
        if(accountHolder == null || accountHolder.isBlank())
        {
            throw new IllegalArgumentException("Invalid account Holder");
        }
        if(balance < 0)
        {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.accountNum = accountNum;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    
    
    void deposit(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Amount should not be negative");
        }
         balance += amount;
        System.out.println(amount + " deposited successfully");
        
    }
    
    abstract void withdraw(double amount);
    
    
    double getBalance()
    {
        return balance;
    }
    
    protected void deductBalance(double amount)
    {
        balance -= amount;
    }
    
    void displayDetails()
    {
        System.out.println("Account Number: " + accountNum);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount 
{
    
    private double minbalance = 1000;
    SavingsAccount(int accountNum,String accountHolder, double balance)
    {
        super(accountNum,accountHolder,balance);
    }
    
    void withdraw(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if(getBalance() - amount < minbalance)
        {
            throw new IllegalArgumentException("Minimum balance of 1000 must be maintained");
        }
        deductBalance(amount);
        System.out.println(amount + " Withdrawn successfully");
    }
}

class CurrentAccount extends BankAccount 
{
    private double limit = 5000;
    
    CurrentAccount(int accountNum,String accountHolder, double balance)
    {
        super(accountNum,accountHolder,balance);
    }
    

    void withdraw(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if(getBalance() - amount < -limit)
        {
            throw new IllegalArgumentException("Overdraft limit of 5000 exceeded");
        }
        deductBalance(amount);
        System.out.println(amount + " Withdrawn successfully");
        
    }
}

class Main 
{
    public static void main(String[] args)
    {
        BankAccount b1 = new SavingsAccount(101,"Hemalatha",5000);
        
        System.out.println("...Saving Account Details...");
        b1.deposit(500);
        b1.displayDetails();
        
        
        System.out.println();
        System.out.println("...Current Account Details...");
        BankAccount wd = new CurrentAccount(102,"Dhivyasri",6000);
        wd.withdraw(500);
        wd.displayDetails();
    }
}
