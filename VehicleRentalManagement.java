import java.util.*;

abstract class Vehicle 
{
    private int regNo;
    private String brand;
    private int price;
    private boolean avail;
    
    Vehicle(int regNo, String brand, int price)
    {
        this.regNo = regNo;
        this.brand = brand;
        this.price = price;
        this.avail = true;
    }
    int getRegNo()
    {
        return regNo;
    }
    
    void rentVehicle()
    {
        if(avail)
        {
            avail = false;
            System.out.println("Vehicle Rented Successfully..");
        }
        else{
            System.out.println("Vehicle is already rented!");
        }
    }
    
    abstract void calculateRentalCharge(int days);
    
    void display()
    {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price: " + price);
        System.out.println("Availability: " + (avail ? "Available" : "Not Available"));
        
    }
    
    
}

class Car extends Vehicle 
{
    Car(int regNo, String brand, int price)
    {
        super(regNo,brand,price);
    } 
    
    void calculateRentalCharge(int days)
    {
        System.out.println("Car Rental Rate: " + (2000 * days));
    }
}

class Bike extends Vehicle 
{
    Bike(int regNo, String brand, int price)
    {
        super(regNo,brand,price);
    }  
    
    void calculateRentalCharge(int days)
    {
        System.out.println("Car Rental Rate: " + (800 * days));
    }
}
class Truck extends Vehicle 
{
    Truck(int regNo, String brand, int price)
    {
        super(regNo,brand,price);
    }  
    
    void calculateRentalCharge(int days)
    {
        System.out.println("Car Rental Rate: " + (5000 * days));
    }
}


class Main 
{
    public static void main(String[] args)
    {
       // Scanner in = new Scanner(System.in);
        Vehicle c = new Car(101,"BMW",500000);
        c.display();
        c.calculateRentalCharge(5);
        c.rentVehicle();
        
        System.out.println("-------");
        
        Vehicle b = new Bike(101,"BMW",200000);
        b.display();
        b.calculateRentalCharge(15);
        b.rentVehicle();
        
        System.out.println("-------");


        Vehicle t = new Truck(101,"BMW",450000);
         t.display();
        t.calculateRentalCharge(15);
    }
}
