abstract class HotelRoom 
{
    private int roomNum;
    private String roomType;
    private double pricePerNight;
    private boolean isBooked;
    
    HotelRoom(int roomNum,String roomType,double pricePerNight)
    {
        this.roomNum = roomNum;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }
    
    void bookRoom()
    {
        if(isBooked)
        {
            throw new IllegalArgumentException("Room already booked");
        }
        if(!isBooked)
        {
            isBooked = true;
            System.out.println("Room booked successfully");
        }
    }
    
    void cancelBooking()
    {
        if(!isBooked)
        {
            throw new IllegalArgumentException("Room is not yet booked");
        }
        if(isBooked)
        {
            isBooked = false;
            System.out.println("Room cancelled successfully");
        }
    }
    

    double getPricePerNight()
    {
        return pricePerNight;
    }
    
    abstract double calculateBill(int nights);
    
    void displayDetails()
    {
        System.out.println("Room Number: " + roomNum);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price Per Night: " + pricePerNight);
        System.out.println("Booking Status: " + (isBooked ? "Booked" : "Available"));
    }
    
}

class StandardRoom extends HotelRoom 
{
    private boolean hasAC;
    StandardRoom(int roomNum,String roomType,int pricePerNight,boolean hasAC)
    {
        super(roomNum,roomType,pricePerNight);
        this.hasAC = hasAC;
    }
    
    
    @Override
    double calculateBill(int nights)
    {
        if(nights <= 0)
        {
            throw new IllegalArgumentException("Nights must be positive");
        }
        double bill = getPricePerNight() * nights;
        if(hasAC)
        {
            bill += nights * 500; 
        }
       
         return bill;
    }
}


class DeluxeRoom extends HotelRoom 
{
    private boolean hasBalcony;
    DeluxeRoom(int roomNum,String roomType,int pricePerNight,boolean hasBalcony)
    {
        super(roomNum,roomType,pricePerNight);
        this.hasBalcony = hasBalcony;
    }
    
    
    @Override
    double calculateBill(int nights)
    {
        double bill = getPricePerNight() * nights;
        bill += bill * 0.10;
        
        return bill;
    }
}


class SuiteRoom extends HotelRoom 
{
    private boolean hasAC;
    SuiteRoom(int roomNum,String roomType,int pricePerNight,boolean hasAC)
    {
        super(roomNum,roomType,pricePerNight);
        this.hasAC = hasAC;
    }
    
    @Override
    double calculateBill(int nights)
    {
        if(nights <= 0)
        {
            throw new IllegalArgumentException("Nights must be positive");
        }
        double bill = getPricePerNight() * nights;
        bill += bill * 0.18;
        
        return bill;
    }
    
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("-----Standard Room-----");
        HotelRoom s = new StandardRoom(101,"Standard",450,true);
        s.bookRoom();
        s.displayDetails();
        System.out.println("Total Bill:" + s.calculateBill(3));
        
        System.out.println();
        System.out.println("-----Deluxe Room-----");
         HotelRoom d = new DeluxeRoom(101,"Deluxe",750,true);
         d.bookRoom();
     
        d.displayDetails();
        System.out.println("Total Bill:" + d.calculateBill(5));
        d.cancelBooking();
        
        
         System.out.println();
        System.out.println("-----Suite Room-----");
         HotelRoom st = new SuiteRoom(101,"Suite",550,true);
        st.displayDetails();
        System.out.println("Total Bill:" + st.calculateBill(10));
    }
    
}
