abstract class Patient 
{
    private int patientId;
    private String name;
    private int age;
    
    abstract double calculateBill();
   abstract void displayTreatmentType();
    
    Patient(int patientId, String name,int age)
    {
        if(patientId <= 0)
        {
            throw new IllegalArgumentException("Invalid Patient ID");
        }
        
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("Patient Name cannot be empty");
        }
        
        if(age <= 0)
        {
            throw new IllegalArgumentException("Invalid Patient Age");
        }
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }
    
    int getPatientId()
    {
        return patientId;
    }
    
    String getName()
    {
        return name;
    }
    int getAge()
    {
        return age;
    }
    
    
    void display()
    {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + age);
    }
    
    
}

class General extends Patient 
{
    General(int patientId, String name,int age)
    {
        super(patientId,name, age);
    }
    
    double calculateBill()
    {
        return 500;
    }
    
    void displayTreatmentType()
    {
        System.out.println("Treatment Type: General Consultation");
    }
}

class Emergency extends Patient 
{
    Emergency(int patientId, String name,int age)
    {
        super(patientId,name, age);
    }
    
    double calculateBill()
    {
        return 1500;
    }
    
    void displayTreatmentType()
    {
        System.out.println("Treatment Type: Emergency Treatment - High Priority");
    }
    
    
    
    
}
class Insurance extends Patient 
{
    Insurance(int patientId, String name,int age)
    {
        super(patientId,name, age);
    }
    
    double calculateBill()
    {
        double fee = 1000;
        double dis = fee * 20/100;
        return fee - dis;
    }
    
    void displayTreatmentType()
    {
        System.out.println("Treatment Type: Insurance - covered Treatment");
    }
}

class Main 
{
    public static void main(String[] args)
    {
        Patient p1 = new General(101,"Hemalatha",21);
       
        System.out.println("Bill: " + p1.calculateBill());
        p1.displayTreatmentType();
        p1.display();
        System.out.println("-------");
        
        Patient p2 = new Emergency(102,"Naveen",20);
       
        System.out.println("Bill: " + p2.calculateBill());
        p2.displayTreatmentType();
        p2.display();
        
        System.out.println("--------");

        
        Patient p3 = new Insurance(103,"Subhash",19);
        System.out.println("Bill: " + p3.calculateBill());
        p3.displayTreatmentType();

        p3.display();
        
     

        
    }
}
