abstract class DeliveryOrder 
{
    private int orderId;
    private String custName;
    private int delDist;
    private int delFee;
    private boolean isDelivered;
    
    
    DeliveryOrder(int orderId,String custName,int delDist,int delFee)
    {
        if(orderId <=0)
        {
            throw new IllegalArgumentException("Invalid Order ID");
        }
        if(custName == null || custName.isBlank())
        {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        if(delDist <=0)
        {
            throw new IllegalArgumentException("Distance must be positive");
        }
        if(delFee < 0)
        {
            throw new IllegalArgumentException("Delivery Fee cannot be negative");
        }
        this.orderId = orderId;
        this.custName = custName;
        this.delDist = delDist;
        this.delFee = delFee;
        this.isDelivered = false;
    }
    
    abstract double calculateTotalDeliveryFee();
    
    void markAsDelivered()
    {
        if(isDelivered)
        {
            throw new IllegalArgumentException("Order is already Delivered..");
        }
        isDelivered = true;
        System.out.println("Order Delivered successfully");
    }
    
    int getDeliveryFee()
    {
        return delFee;
    }
    
    protected void checkDeliveryStatus()
    {
        if(isDelivered)
        {
            throw new IllegalArgumentException("Order is already Delivered");
        }
    }
    
    void displayOrderDetails()
    {
       System.out.println("Order ID: " + orderId);
       System.out.println("Customer Name: " + custName);
       System.out.println("Delivery Distance: " + delDist);
       System.out.println("Delivery Fee: " + delFee);
       System.out.println("Delivery Status: "  + (isDelivered ?  "Delivered" : "Not Delivered"));
    }
}


class NormalDelivery extends DeliveryOrder 
{
    private boolean isPeakHour;
    
    NormalDelivery(int orderId,String custName,int delDist,int delFee,boolean isPeakHour)
    {
        super(orderId,custName,delDist,delFee);
        this.isPeakHour = isPeakHour;
    }
    

     @Override
     double calculateTotalDeliveryFee()
     {
         double total;
         if(isPeakHour)
         {
              return getDeliveryFee() + 30;
         }
         
         return getDeliveryFee();
     }
    
}

class ExpressDelivery extends DeliveryOrder 
{
    private int priorityLevel;
    ExpressDelivery(int orderId,String custName,int delDist,int delFee,int priorityLevel)
    {
        super(orderId,custName,delDist,delFee);
        if(priorityLevel < 1 || priorityLevel > 3)
        {
            throw new IllegalArgumentException("Priority Level should be within 1-3");
        }
        this.priorityLevel = priorityLevel;
    }

    @Override
    double calculateTotalDeliveryFee()
    {
        return getDeliveryFee() + (priorityLevel * 50);
    }
}

class ScheduledDelivery extends DeliveryOrder 
{
    private int scheduledHour;
    ScheduledDelivery(int orderId,String custName,int delDist,int delFee,int scheduledHour)
    {
        super(orderId,custName,delDist,delFee);
        if(scheduledHour < 0 || scheduledHour > 23)
        {
            throw new IllegalArgumentException("scheduled Hour should be within 0-23");
        }
        this.scheduledHour = scheduledHour;
    }
    

    @Override
    double calculateTotalDeliveryFee()
    {
        if(scheduledHour >= 18 && scheduledHour <= 22)
        {
            return getDeliveryFee() + 40;
        }
        return getDeliveryFee();
    }
    
}


class Main 
{
    public static void main(String[] args)
    {
        
        System.out.println("-------Normal Delivery--------");
        DeliveryOrder normal = new NormalDelivery(101,"Hema",4,9,false);
        normal.markAsDelivered();
        normal.displayOrderDetails();
        System.out.println("Total Delivery Fee: " + normal.calculateTotalDeliveryFee());
        
        System.out.println();
        
        System.out.println("--------Express Delivery-------");
        DeliveryOrder express = new ExpressDelivery(102,"Dhivya",2,100,2);
        express.displayOrderDetails();
        System.out.println("Total Delivery Fee: " + express.calculateTotalDeliveryFee());
        
        System.out.println();
        
        System.out.println("---------Scheduled Delivery------");
        
         DeliveryOrder schedule = new ScheduledDelivery(103,"Dharani",7,68,20);
         schedule.displayOrderDetails();
        System.out.println("Total Delivery Fee: " + schedule.calculateTotalDeliveryFee());
        
        

    }
}
