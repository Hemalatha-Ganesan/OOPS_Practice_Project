import java.util.*;

abstract class Payment
{
	private int transId;
	private String name;
	private int amt;
	private boolean status;

	Payment(int transId, String name, int amt)
	{
	    if(transId <= 0)
	    {
	        throw new IllegalArgumentException("Transaction ID must be positive");
	    }
	    
	    if(amt <= 0)
	    {
	        throw new IllegalArgumentException("Amount must be positive");
	    }
	    
	    if(name == null || name.trim().isEmpty())
	    {
	        throw new IllegalArgumentException("Customer Name cannot be Empty");
	    }
		this.transId = transId;
		this.name = name;
		this.amt = amt;
		this.status = false;
	}
   
	abstract void processPayment(int amt);
	int getId()
	{
	    return transId;
	}
	String getName()
	{
	    return name;
	}
	int getAmt()
	{
	    return amt;
	}

	void display()
	{
		System.out.println("Transaction ID: " + transId);
		System.out.println("Customer Name: " + name);
		System.out.println("Payment Amount: " + amt);
	}
}

class CreditCard extends Payment
{
	CreditCard(int transId, String name, int amt)
	{
		super(transId,name,amt);
	}

	@Override
	void processPayment(int amt)
	{
	    double fee = amt * 0.02;
	    double tot = amt + fee;
		System.out.println("Processing Fee: Rs. " + fee);
		System.out.println("Total Amount: Rs. " + tot);
	}
	
	

}

class UPI extends Payment
{
	UPI(int transId, String name, int amt)
	{
		super(transId,name,amt);
	}

	@Override
	void processPayment(int amt)
	{
	    double fee = amt * 0.005;
	    double tot = amt + fee;
		System.out.println("Processing Fee: Rs. " + fee);
		System.out.println("Total Amount: Rs. " + tot);
	}
}

class NetBanking extends Payment
{
	NetBanking(int transId, String name, int amt)
	{
		super(transId,name,amt);
	}

	@Override
	void processPayment(int amt)
	{
		 double fee = amt * 0.01;
	    double tot = amt + fee;
		System.out.println("Processing Fee: Rs. " + fee);
		System.out.println("Total Amount: Rs. " + tot);
	}
}

class Main
{
	public static void main(String[] args)
	{
		Payment c = new CreditCard(101,"Hema",10000);
		System.out.println("------Enter Credit Card Payment: -------- ");
		c.display();
		c.processPayment(10000);
         
       System.out.println();
		Payment upi = new UPI(102,"Dhivya",5000);
		 System.out.println("--------Enter UPI Card Payment: ---------");
        upi.display();
        upi.processPayment(5000);
        
        System.out.println();
		Payment net = new NetBanking(103,"Dharani",20000);
		 System.out.println("---------Enter NetBanking Card Payment:------ ");
        net.display();
        net.processPayment(20000);

	}
}
