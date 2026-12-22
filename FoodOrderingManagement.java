abstract class FoodOrder 
{
    private int orderId;
    private String custName;
    private String foodItem;
    private int quantity;
    private int pricePerItem;
    private boolean orderStatus;
    
    FoodOrder(int orderId,String custName,String foodItem,int quantity,int pricePerItem)
    {
        this.orderId = orderId;
        this.custName = custName;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
        this.orderStatus = false;
    }
    
    abstract double calculateBill();
    
    int getQuantity()
    {
        return quantity;
    }
    int getPricePerItem()
    {
        return pricePerItem;
    }
    
    void placeOrder()
    {
        if(orderStatus)
        {
            throw new IllegalArgumentException("Order is already placed..");
        }
        orderStatus = true;
        System.out.println("Order Placed Successfully..");
    }
    
    void cancelOrder()
    {
        if(!orderStatus)
        {
            throw new IllegalArgumentException("Order is not placed yet..");
        }
        orderStatus = false;
        System.out.println("Order Cancelled Successfully");
    }
    
    void display()
    {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + custName);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price Per Item: " + pricePerItem);
    }
}

class DinelnOrder extends FoodOrder 
{
    DinelnOrder(int orderId,String custName,String foodItem,int quantity,int pricePerItem)
    {
        super(orderId,custName,foodItem,quantity,pricePerItem);
    }
    
    @Override
    double calculateBill()
    {
        double foodamt = getQuantity() * getPricePerItem();
        double serCharg = foodamt * 0.05;
        double gst = foodamt * 0.05;
        
        return foodamt + serCharg + gst;
    }

}

class TakeawayOrder extends FoodOrder 
{
    TakeawayOrder(int orderId,String custName,String foodItem,int quantity,int pricePerItem)
    {
        super(orderId,custName,foodItem,quantity,pricePerItem);
    }
    
    double calculateBill()
    {
        double foodamt = getQuantity() * getPricePerItem();
        double packcharge = 30;
        double gst = foodamt * 0.05;
        return foodamt + packcharge + gst;
        
    }
}

class DeliveryOrder extends FoodOrder 
{
    DeliveryOrder(int orderId,String custName,String foodItem,int quantity,int pricePerItem)
    {
        super(orderId,custName,foodItem,quantity,pricePerItem);
    }

  @override
     double calculateBill()
    {
        double foodamt = getQuantity() * getPricePerItem();
        double delcharge = 50;
        double gst = foodamt * 0.05;
        return foodamt + delcharge + gst;
        
    }
   
    
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("-----DinelOrder------");
        FoodOrder d = new DinelnOrder(101,"Hema","Briyani",1,120);
        d.display();
        System.out.println("Total Bill: " + d.calculateBill());
        
        System.out.println("------TakeAwayOrder------");
        FoodOrder t = new TakeawayOrder(102,"Dhivya","Chicken rice",2,90);
        t.display();
        System.out.println("Total Bill: " + t.calculateBill());
        
        System.out.println("-------DeliveryOrder------");
        FoodOrder del = new DeliveryOrder(103,"Dharani", "ChickenGravy",1,100);
        del.display();
        System.out.println("Total Bill: " + del.calculateBill());
        
        
        
        
    }
}



