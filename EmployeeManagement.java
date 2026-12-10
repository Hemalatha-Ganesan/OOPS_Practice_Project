abstract class Employee 
{
    private int EmpId;
    private String name;
    private int sal;
    
    abstract double calculateSalary();
    
    Employee(int EmpId,String name,int sal)
    {
        if(EmpId <= 0)
        {
            throw new IllegalArgumentException("Employee ID must be Positive");
        }
        if(name ==  null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if(sal <= 0)
        {
            throw new IllegalArgumentException("Salary should be greater than zero.");
        }
        this.EmpId = EmpId;
        this.name = name;
        this.sal = sal;
    }
    
    double getSal()
    {
        return sal;
    }
    
    void display()
    {
        System.out.println("ID: " + EmpId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: $ " + sal);
        
    }
    
}

class Developer extends Employee 
{
    Developer(int EmpId,String name,int sal)
    {
        super(EmpId,name,sal);
    }
    
    @Override
    double calculateSalary()
    {
       return getSal() + 5000;
    }
}

class Manager extends Employee 
{
    Manager(int EmpId,String name,int sal)
    {
        super(EmpId,name,sal);
    }
    
    @Override
    double calculateSalary()
    {
       return getSal() + 10000;
    }
}


class Main 
{
    public static void main(String[] args)
    {
        Employee e1 = new Developer(101,"Hema",75000);
        Employee e2 = new Manager(102,"dhivya",120000);
        
        e1.display();
        System.out.println("Total Salary:" + e1.calculateSalary());
        
        System.out.println("------");
         e2.display();
        System.out.println("Total Salary:" + e2.calculateSalary());

    }
}
