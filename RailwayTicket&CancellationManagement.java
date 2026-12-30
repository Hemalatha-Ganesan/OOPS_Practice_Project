abstract class TrainTicket 
{
    private int ticketId;
    private String passengerName;
    private int trainNum;
    private int ticketFare;
    private boolean isBooked;
    
    TrainTicket(int ticketId,String passengerName,int trainNum,int ticketFare)
    {
        if(ticketId <= 0)
        {
            throw new IllegalArgumentException("Ticket ID must be positive");
        }
        if(passengerName == null || passengerName.isBlank())
        {
           throw new IllegalArgumentException("Passenger Name cannot be null or empty");  
        }
        if(trainNum < 0)
        {
            throw new IllegalArgumentException("Train Number must be positive");
        }
        
         if(ticketFare < 0)
        {
            throw new IllegalArgumentException("Ticket Fare must be positive");
        }
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.trainNum = trainNum;
        this.ticketFare = ticketFare;
    }
    
    void bookTicket()
    {
        if(isBooked)
        {
          throw new IllegalArgumentException("Ticket is already booked");  
        }
        isBooked = true;
        System.out.println("Ticket booked successfully");
    }
    
    void cancelTicket()
    {
        if(!isBooked)
        {
          throw new IllegalArgumentException("Ticket is not booked yet");  
        }
        isBooked = false;
        System.out.println("Ticket cancelled successfully");
    }
    
    int getTicketFare()
    {
        return ticketFare;
    }
    
    protected void checkBookingStatus()
    {
        if(!isBooked)
        {
           throw new IllegalArgumentException("Ticket is not booked");   
        }
    }
    abstract double calculateCancellationCharge(int hoursBeforeJourney);
    
    void getTicketDetails()
    {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Train Number: " + trainNum);
        System.out.println("Ticket Fare: " + ticketFare);
    }
    
}

class GeneralTicket extends TrainTicket 
{
    private int daysBeforeJourney;
     GeneralTicket(int ticketId,String passengerName,int trainNum,int ticketFare,int daysBeforeJourney)
     {
         super(ticketId,passengerName,trainNum,ticketFare);
         this.daysBeforeJourney = daysBeforeJourney;
     }
     
     
     @Override
     double calculateCancellationCharge(int hoursBeforeJourney)
     {
         checkBookingStatus();
         if(hoursBeforeJourney < 0)
         {
             throw new IllegalArgumentException("Hours cannot be negative");
         }
         double rate;
         if(hoursBeforeJourney >= 24)
         {
             rate = 0.10;
         }
         else{
             rate = 0.50;
         }
         return getTicketFare() * rate;
     }
     
} 


class SleeperTicket extends TrainTicket 
{
    private String berthPreference;
    SleeperTicket(int ticketId,String passengerName,int trainNum,int ticketFare,String berthPreference)
    {
         super(ticketId,passengerName,trainNum,ticketFare);
         this.berthPreference = berthPreference;
    }
    
    double calculateCancellationCharge(int hoursBeforeJourney)
    {
        
        checkBookingStatus();
        double rate;
        if(hoursBeforeJourney < 0)
         {
             throw new IllegalArgumentException("Hours cannot be negative");
         }
        if(hoursBeforeJourney >= 24)
        {
            rate = 0.20;
        }
        else{
            rate = 0.50;
        }
        return getTicketFare() * rate;
    }
     
} 
    
class ACTicket extends TrainTicket 
{
    private String acType;
    ACTicket(int ticketId,String passengerName,int trainNum,int ticketFare,String acType)
    {
         super(ticketId,passengerName,trainNum,ticketFare);
         this.acType = acType;
    }
     
    @Override
    double calculateCancellationCharge(int hoursBeforeJourney)
    {
        
        checkBookingStatus();
         double rate;
         if(hoursBeforeJourney < 0)
         {
             throw new IllegalArgumentException("Hours cannot be negative");
         }
        if(hoursBeforeJourney >= 24)
        {
            rate = 0.25;
        }
        else{
            rate = 0.60;
        }
        return getTicketFare() * rate;
    }
    
} 

class Main 
{
    public static void main(String[] args)
    {
        
        System.out.println("-----General Ticket Booking-------");
        TrainTicket general = new GeneralTicket(101,"hema",190,70,5);
        general.getTicketDetails();
        general.bookTicket();
        System.out.println("Cancellation Charge: " + general.calculateCancellationCharge(5));
        
        System.out.println();
        System.out.println("-----Sleeper Ticket Booking-------");
        System.out.println();
        
        TrainTicket sleep = new SleeperTicket(102,"dhivya",189,250,"LOWER");
        sleep.getTicketDetails();
        sleep.bookTicket();
        System.out.println("Cancellation Charge: " + sleep.calculateCancellationCharge(5));


       System.out.println();
        System.out.println("-----AC Ticket Booking-------");
        System.out.println();
        
        TrainTicket ac = new ACTicket(103,"Dharani",190,900,"AC1");
        ac.getTicketDetails();
        ac.bookTicket();
        System.out.println("Cancellation Charge: " + ac.calculateCancellationCharge(5));
    }
}
    
    
    
    
