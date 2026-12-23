abstract class SmartDevice 
{
    private int deviceId;
    private String devName;
    private boolean isPoweredOn;
    private int powerRating;
    
    SmartDevice(int deviceId,String devName,int powerRating)
    {
        if(deviceId <= 0)
          throw new IllegalArgumentException("Invalid Device ID");

        if(devName == null || devName.isBlank())
         throw new IllegalArgumentException("Device name cannot be empty");

       if(powerRating <= 0)
           throw new IllegalArgumentException("Power rating must be positive");
        this.deviceId = deviceId;
        this.devName = devName;
        this.powerRating = powerRating;
        this.isPoweredOn = false;
    }
    void turnOn()
    {
        if(isPoweredOn)
        {
            throw new IllegalArgumentException("Device is already ON");
        }
        isPoweredOn = true;
        System.out.println("Device Turned ON successfully");
    }
    void turnOff()
    {
        if(!isPoweredOn)
        {
            throw new IllegalArgumentException("Device is already OFF");
        }
        isPoweredOn = false;
        System.out.println("Device Turned OFF successfully");
    }
    
    int getPower()
    {
        return powerRating;
    }
    
   abstract double calculatePowerConsumption(int hrs);
    void displayDetails()
    {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + devName);
        System.out.println("Power Rating: " + powerRating);
    }
}

class SmartLight extends SmartDevice 
{
    private int brightLevel;
    SmartLight(int deviceId,String devName,int powerRating,int brightLevel)
    {
        super(deviceId,devName,powerRating);
        this.brightLevel = brightLevel;
    }
    
    @Override
    double calculatePowerConsumption(int hrs)
     {
         double cons = (getPower() * hrs * brightLevel)/100;
         return cons;
     }
}

class SmartFan extends SmartDevice 
{
    private int speedlevel;
    SmartFan(int deviceId,String devName,int powerRating,int speedlevel)
    {
        super(deviceId,devName,powerRating);
        this.speedlevel = speedlevel;
    }
    
     @Override
     double calculatePowerConsumption(int hrs)
     {
         double cons = (getPower() * hrs * speedlevel)/5.0;
         return cons;
     }
}

class SmartAC extends SmartDevice 
{
    private int temp;
    SmartAC(int deviceId,String devName,int powerRating,int temp)
    {
        super(deviceId,devName,powerRating);
        if(temp < 16 || temp > 30)
        {
            throw new IllegalArgumentException("Temperature must between 16 and 30");
        }
        this.temp = temp;
    }
    
    @Override
     double calculatePowerConsumption(int hrs)
     {
         double cons = (getPower() * hrs);
         return cons;
     }
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("----Smart Light Consumption-----");

        SmartDevice lght = new SmartLight(101,"LED",5,8);
        lght.displayDetails();
        lght.turnOn();
        System.out.println("Power Consumption Total: " + lght.calculatePowerConsumption(5));
        
        System.out.println();
        
        System.out.println("----Smart Fan Consumption-----");
        SmartDevice fan = new SmartFan(102,"Crompton",10,5);
        fan.displayDetails();
        fan.turnOn();
        System.out.println("Power Consumption Total: " + fan.calculatePowerConsumption(12));
        
        System.out.println();
         System.out.println("----AC Consumption-----");
        SmartDevice AC = new SmartAC(130,"Samsung",30,24);
        AC.displayDetails();
        AC.turnOn();
        System.out.println("Power Consumption Total: " + AC.calculatePowerConsumption(6));
    }
}

