abstract class DeliveryPartner
{
    private String partnerName;
    private int partnerId;
    private boolean isAvailable;
    
    abstract double calculateDeliveryCharge(double dist);
    
    DeliveryPartner(String partnerName,int partnerId, boolean isAvailable)
    {
        this.partnerName = partnerName;
        this.partnerId = partnerId;
        this.isAvailable = isAvailable;
    }
    
    void updateAvailability(boolean status)
    {
        this.isAvailable = status;
    }
    
    void display()
    {
        System.out.println("Partner Name: " + partnerName);
        System.out.println("Partner ID: " + partnerId);
        System.out.println("Available: " + isAvailable);
    }
}

class BikeDelivery extends DeliveryPartner 
{
    BikeDelivery(String partnerName,int partnerId,boolean isAvailable)
    {
        super(partnerName,partnerId,isAvailable);
    }
    
    @Override
    double calculateDeliveryCharge(double dist)
    {
          return dist * 10.0;
    }
}

class CarDelivery extends DeliveryPartner 
{
    CarDelivery(String partnerName,int partnerId, boolean isAvailable)
    {
        super(partnerName,partnerId,isAvailable);
    }
    
    @Override
    double calculateDeliveryCharge(double dist)
    {
        return dist * 20.0;
    }
}

class Main 
{
    public static void main(String[] args)
    {
        DeliveryPartner d1 = new BikeDelivery("Hema",101,true);
        d1.display();
        System.out.println("Delivery Charge for Bike: " + d1.calculateDeliveryCharge(5));
        
        System.out.println("---------");
        
        DeliveryPartner d2 = new CarDelivery("Dhivya",102,true);
        d2.display();
        System.out.println("Delivery Charge for Car: " + d2.calculateDeliveryCharge(10));

        
    }
}
