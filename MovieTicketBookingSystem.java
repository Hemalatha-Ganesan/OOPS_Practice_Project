abstract class Ticket 
{
    private int ticketId;
    private String movieName;
    private String seatNum;
    private boolean isBooked;
    
    
    Ticket(int ticketId,String movieName,String seatNum)
    {
        if(ticketId <= 0) throw new IllegalArgumentException("Ticket ID should not be negative");
        if(movieName == null || movieName.isEmpty())
        {
            throw new IllegalArgumentException("Movie Name should not be empty"); 
        }
          if(seatNum == null || seatNum.isEmpty())
        {
            throw new IllegalArgumentException("Seat Number should not be empty"); 
        }
        this.ticketId = ticketId;
        this.movieName = movieName;
        this.seatNum = seatNum;
        this.isBooked = false;
    }
    void bookTicket()
    {
        if(isBooked)
        {
            throw new IllegalArgumentException("Ticket is already booked");
        }
            isBooked = true;
            System.out.println("Ticket Booked Successfully");
        
    }
    
     void cancelTicket()
    {
        if(!isBooked)
        {
            throw new IllegalArgumentException("Ticket is not booked");
        }
       isBooked = false;
        System.out.println("Ticket Cancelled Successfully");
        
    }
    boolean isAvailable()
    {
        return !isBooked;
    }
    
    abstract double calculatePrice();
    
    void displayDetails()
    {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNum);
        System.out.println("Ticket Price: " + calculatePrice());
        System.out.println("Booking Status: " + isBooked);
    }
}

class RegularTicket extends Ticket 
{
    RegularTicket(int ticketId,String movieName,String seatNum)
    {
        super(ticketId,movieName,seatNum);
    }
    
    @Override
    double calculatePrice()
    {
        return 150;
    }
    
    
}

class PremiumTicket extends Ticket 
{
    PremiumTicket(int ticketId,String movieName,String seatNum)
    {
        super(ticketId,movieName,seatNum);
    }
    
    
    @Override
    double calculatePrice()
    {
        return 300 + 50;
    }
}


class Main 
{
    public static void main(String[] args)
    {
        Ticket r = new RegularTicket(101,"AOT","A12");
        System.out.println("Regular Ticket Available: " + r.isAvailable());
        r.bookTicket();
       
        r.displayDetails();
        
        System.out.println("-------------");
        Ticket p = new PremiumTicket(102,"Meesaya Murukku-2","B08");
        System.out.println("Premium Ticket Available: " + p.isAvailable());
        p.bookTicket();
        p.displayDetails();
    }
}
