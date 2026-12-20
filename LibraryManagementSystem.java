abstract class Member 
{
    private int memberId;
    private String memberName;
    private int borrowedBooksCount;
    
    Member(int memberId,String memberName, int borrowedBooksCount,int maxbooks)
    {
        this.memberId = memberId;
        this.memberName = memberName;
        if(borrowedBooksCount < 0 || borrowedBooksCount > maxbooks)
        {
            throw new IllegalArgumentException("Borrowed Book should not exceeds more tha 3");
        }
        this.borrowedBooksCount = borrowedBooksCount;
    }
    
    abstract int calculateFine(int overdueDays);
    
    void display()
    {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Borrowed Book Count: " + borrowedBooksCount);
    }
}

class StudentMember extends Member 
{
    StudentMember(int memberId,String memberName, int borrowedBooksCount)
    {
        super(memberId,memberName,borrowedBooksCount,3);
    }
    
    @Override
    int calculateFine(int overdueDays)
    {
        if(overdueDays < 0)
        {
            throw new IllegalArgumentException("Invalid OverDue days.");
        }
        return 2*overdueDays;
    }
}

class FacultyMember extends Member 
{
    FacultyMember(int memberId,String memberName, int borrowedBooksCount)
    {
        super(memberId,memberName,borrowedBooksCount,5);
    }
    
    @Override
    int calculateFine(int overdueDays)
    {
        if(overdueDays < 0)
        {
            throw new IllegalArgumentException("Invalid OverDue days.");
        }
        return 1 * overdueDays;
    }
}


class Main 
{
    public static void main(String[] args)
    {
        Member s = new StudentMember(101,"Hema",3);
        Member f = new FacultyMember(102,"Dhivya",1);
        
        
        System.out.println("-----Student Member Details-------");
        s.display();
        System.out.println("Fine amount: " + s.calculateFine(3));
        
        System.out.println();
        
         System.out.println("-----Faculty Member Details-------");
        f.display();
        System.out.println("Fine amount: " + f.calculateFine(3));
        
        try{
            Member s2 = new StudentMember(103,"Dharani",4);
            s2.display();
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
