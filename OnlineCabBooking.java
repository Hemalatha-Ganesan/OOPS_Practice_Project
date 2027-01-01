import java.util.*;
abstract class Cab 
{
   private int bookingId;
   private String custName;
   private int dist;
   private boolean isBooked;
   
   Cab(int bookingId,String custName,int dist)
   {
       if(bookingId <= 0)
       {
           throw new IllegalArgumentException("Booking ID must be positive");
       }
       
       if(custName == null || custName.isBlank())
       {
           throw new IllegalArgumentException("Customer Name cannot be blank");
       }
       
       if(dist <= 0)
       {
           throw new IllegalArgumentException("dist must be positive");
       }
       this.bookingId = bookingId;
       this.custName = custName;
       this.dist = dist;
   }
   void bookCab()
   {
       if(isBooked)
       {
           throw new IllegalStateException("Cab is already booked");
       }
       isBooked = true;
       System.out.println("Cab booked Successfully");
   }
   
   void cancelBooking()
   {
       if(!isBooked)
       {
           throw new IllegalStateException("Cab is not yet booked");
       }
       isBooked = false;
       System.out.println("Cab cancelled Successfully");
   }
   
   protected void checkBookingStatus()
   {
       if(!isBooked)
       {
         throw new IllegalStateException("Cab is not yet booked");  
       }
   }
   
   void getBookingDetails()
   {
       System.out.println("Booking Id: " + bookingId);
       System.out.println("Customer Name: "+ custName);
       System.out.println("Distance: " + dist);
   }
   abstract int calculateFare(int dist);
}


class MiniCab extends Cab 
{
    MiniCab(int bookingId,String custName,int dist)
    {
        super(bookingId,custName,dist);
    }
    
    @Override
    int calculateFare(int dist)
    {
        return 50 + dist * 12;
    }
    
    
}


class SedanCab extends Cab 
{
    SedanCab(int bookingId,String custName,int dist)
    {
        super(bookingId,custName,dist);
    }
    
    @Override
    int calculateFare(int dist)
    {
        return 100 + dist * 18;
    }
}


class SUVCab extends Cab 
{
    SUVCab(int bookingId,String custName,int dist)
    {
        super(bookingId,custName,dist);
    }
    
    
    @Override
    int calculateFare(int dist)
    {
        return 150 + dist * 25;
    }
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("------Mini Cab Booking------");
        Cab mini = new MiniCab(101,"Hema",5);
        mini.bookCab();
        mini.getBookingDetails();
        System.out.println("Total Cost: " + mini.calculateFare(5));
        
        System.out.println();
        System.out.println("------Sedan Cab Booking------");
        
        
        Cab sedan  = new SedanCab(102,"Dhivyasri",4);
        sedan.bookCab();
        sedan.getBookingDetails();
         System.out.println("Total Cost: " + sedan.calculateFare(4));
         
         
         System.out.println();
         System.out.println("------SUV Cab Booking-----");
        Cab suv = new SUVCab(103,"dharani",6);
        suv.bookCab();
        suv.getBookingDetails();
         System.out.println("Total Cost: " + suv.calculateFare(6));
        
    }
}

