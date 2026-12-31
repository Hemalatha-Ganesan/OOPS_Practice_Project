abstract class InsurancePolicy 
{
    private int policyId;
    private String policyHolderName;
    private int sumInsured;
    private int premiumAmount;
    private boolean isActive;
    
    InsurancePolicy(int policyId,String policyHolderName,int sumInsured,int premiumAmount)
    {
        if(policyId <= 0)
            throw new IllegalArgumentException("Invalid Policy ID");

        if(policyHolderName == null || policyHolderName.isBlank())
            throw new IllegalArgumentException("Invalid Policy Holder Name");

        if(sumInsured <= 0)
            throw new IllegalArgumentException("Sum Insured must be positive");

        if(premiumAmount <= 0)
           throw new IllegalArgumentException("Premium Amount must be positive");
        this.policyId = policyId;
        this.policyHolderName = policyHolderName;
        this.sumInsured = sumInsured;
        this.premiumAmount = premiumAmount;
        this.isActive = false;
    }
    
    void activatePolicy()
    {
        if(isActive)
        {
            throw new IllegalArgumentException("Policy is already activated");
        }
        isActive = true;
        System.out.println("Policy is activated");
    }
    
     void deactivatePolicy()
    {
        if(!isActive)
        {
            throw new IllegalArgumentException("Policy is not  activated");
        }
        isActive = false;
        System.out.println("Policy is deactivated");
    }
    
    void checkPolicyStatus()
    {
        if(!isActive)
        {
            throw new IllegalArgumentException("Policy is not activated");
        }
    }
    protected int getSumInsured()
    {
        return sumInsured;
    }
    
    void getPolicyDetails()
    {
        System.out.println("Policy ID: " + policyId);
        System.out.println("Policy Holder Name: " + policyHolderName);
        System.out.println("Sum Insured: " + sumInsured);
        System.out.println("Premium Amount: " + premiumAmount);
    }
    abstract double calculateClaimAmount(double claimedAmount);
}

class HealthInsurance extends InsurancePolicy 
{
    HealthInsurance(int policyId,String policyHolderName,int sumInsured,int premiumAmount)
    {
        super(policyId,policyHolderName,sumInsured,premiumAmount);
    }
    
    @Override
    double calculateClaimAmount(double claimedAmount)
    {
        double amt;
        checkPolicyStatus();
        if(claimedAmount <= 0)
        {
            throw new IllegalArgumentException("Claim amount must be positive");
        }
        if(claimedAmount > getSumInsured())
        {
            throw new IllegalArgumentException("Claim exceed sum insured");
        }
        return 0.80 * claimedAmount;
    }
}



class VehicleInsurance extends InsurancePolicy 
{
    VehicleInsurance(int policyId,String policyHolderName,int sumInsured,int premiumAmount)
    {
        super(policyId,policyHolderName,sumInsured,premiumAmount);
    }
    
    
    @Override
    double calculateClaimAmount(double claimedAmount)
    {
        double amt;
         checkPolicyStatus();
        if(claimedAmount <= 0)
        {
            throw new IllegalArgumentException("Claim amount must be positive");
        }
        if(claimedAmount > getSumInsured())
        {
            throw new IllegalArgumentException("Claim exceed sum insured");
        }
        return 0.90 * claimedAmount;
    }
}



class HomeInsurance extends InsurancePolicy 
{
    HomeInsurance(int policyId,String policyHolderName,int sumInsured,int premiumAmount)
    {
        super(policyId,policyHolderName,sumInsured,premiumAmount);
    }
    
    
    @Override
    double calculateClaimAmount(double claimedAmount)
    {
        double amt;
         checkPolicyStatus();
        if(claimedAmount <= 0)
        {
            throw new IllegalArgumentException("Claim amount must be positive");
        }
        if(claimedAmount > getSumInsured())
        {
            throw new IllegalArgumentException("Claim exceed sum insured");
        }
        return 0.75 * claimedAmount;
    }
}

class Main 
{
    public static void main(String[] args)
    {
        System.out.println("----Health Insurance Policy------");
        InsurancePolicy health = new HealthInsurance(101,"Hemalatha",200000,75000);
        health.getPolicyDetails();
         health.activatePolicy();
        System.out.println("Claim Amount:" + health.calculateClaimAmount(75000));
       
        
        System.out.println();
        System.out.println("-----Vehicle Insurance Policy-----");
        System.out.println();
        
        InsurancePolicy vehicle = new VehicleInsurance(102,"Dhivyasri",150000,50000);
        vehicle.getPolicyDetails();
         vehicle.activatePolicy();
        System.out.println("Claim Amount: " + vehicle.calculateClaimAmount(50000));
       
        
        System.out.println();
        System.out.println("------Home Insurance Policy------");
        System.out.println();
        
        InsurancePolicy home = new HomeInsurance(103,"Dharani",500000,100000);
        home.getPolicyDetails();
          home.activatePolicy();
        System.out.println("Claim Amount: " + home.calculateClaimAmount(50000)); 
    }
}
