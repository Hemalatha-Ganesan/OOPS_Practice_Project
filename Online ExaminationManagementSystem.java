abstract class Exam 
{
    private int examId;
    private String stdName;
    private int totalQn;
    private int duration;
    private boolean isSubmitted;
    private boolean isStarted;
    
    Exam(int examId,String stdName,int totalQn,int duration)
    {
        if(examId <= 0)
        {
            throw new IllegalArgumentException("Exam ID must be positive");
        }
        if(stdName == null || stdName.isBlank())
        {
            throw new IllegalArgumentException("Student Name cannot be empty");
        }
        if(totalQn <= 0)
        {
            throw new IllegalArgumentException("Total Questions must be positive"); 
        }
        
        if(duration <= 0)
        {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.examId = examId;
        this.stdName = stdName;
        this.totalQn = totalQn;
        this.duration = duration;
        this.isStarted = false;
        this.isSubmitted = false;
    }
    
    void startExam()
    {
        if(isStarted)
        {
            throw new IllegalArgumentException("Exam is already Started.");
        }
        if(isSubmitted)
        {
            throw new IllegalArgumentException("Exam is already submitted");
        }
        isStarted = true;
        System.out.println("Exam started sucessfully");
    }
    
    void submitExam()
    {
        if(!isStarted)
        {
            throw new IllegalArgumentException("Exam has not started yet.");
        }
        if(isSubmitted)
        {
            throw new IllegalArgumentException("Exam is already submitted");
        }
        
        isSubmitted = true;
        System.out.println("Exam submitted Successfully");
    }
    
    void getExamDetails()
    {
        System.out.println("Exam ID: " + examId);
        System.out.println("Student Name: " + stdName);
        System.out.println("Total Question: " + totalQn);
        System.out.println("Duration: " + duration);
    }
    
    protected void checkSubmissionStatus()
    {
        if(isSubmitted)
        {
             throw new IllegalArgumentException("Exam has already been submitted. Cannot calculate score.");
        }
    }
    
    int getTotalQn()
    {
        return totalQn;
    }
    
    abstract double calculateScore();
    
    
}


class MCQExam extends Exam 
{
    private int crtAns;
    private int wrongAns;
    MCQExam(int examId,String stdName,int totalQn,int duration,int crtAns,int wrongAns)
    {
        super(examId,stdName,totalQn,duration);
        if(crtAns < 0 || wrongAns < 0)
        {
            throw new IllegalArgumentException("Correct and wrong answers cannot be negative");
        }
        
        this.crtAns = crtAns;
        this.wrongAns = wrongAns;
    }
    
    
    @Override
    double calculateScore()
    {
        double score = 0.0;
        if(crtAns + wrongAns <= getTotalQn())
        {
           score = (crtAns * 4) - wrongAns;
        }
        
        return score;
    }
}


class CodingExam extends Exam 
{
    private int problemSolved;
    private int marksPerProblem;
    CodingExam(int examId,String stdName,int totalQn,int duration,int problemSolved,int marksPerProblem)
    {
        super(examId,stdName,totalQn,duration);
        
        if(problemSolved >= 0 && problemSolved <= totalQn)
        {
            this.problemSolved = problemSolved;
        }
        if(marksPerProblem > 0)
        {
           this.marksPerProblem = marksPerProblem; 
        }
    }
    
    @Override
     double calculateScore()
    {
        double score;
        score = problemSolved * marksPerProblem;
        
        return score;
    }
}

class DescriptiveExam extends Exam 
{
    private int marksAwarded;
    private int maximumMarks;
    DescriptiveExam(int examId,String stdName,int totalQn,int duration,int marksAwarded,int maximumMarks)
     {
        super(examId,stdName,totalQn,duration);
        if(marksAwarded < 0)
        {
            throw new IllegalArgumentException("Mark should be positive");
        }
        if(maximumMarks < 0)
        {
            throw new IllegalArgumentException("Maximum mark should be positive");

        }
        this.marksAwarded = marksAwarded;
        this.maximumMarks = maximumMarks;
    }
    
    
    @Override
    double calculateScore()
    {
        double score;
        score = marksAwarded;
        return score;
    }
    
}

class Main 
{
    public static void main(String[] args)
    {
        Exam mcq = new MCQExam(101,"Hemalatha",45,60,35,10);
        System.out.println("Total Score:" + mcq.calculateScore());
        mcq.startExam();
        mcq.submitExam();
        mcq.getExamDetails();
        
        System.out.println();
        System.out.println("--------Coding Exam Result------");
        System.out.println();
        
        Exam coding = new CodingExam(102,"Dhivyasri",5,60,4,25);
        coding.startExam();
        coding.submitExam();
        coding.getExamDetails();
        System.out.println("Total Score:" + coding.calculateScore());
        
        
        System.out.println();
        System.out.println("--------Descriptive Exam Result------");
        System.out.println();
        
        Exam desc = new DescriptiveExam(103,"Dharani",10,60,70,100);
        desc.getExamDetails();
        System.out.println("Total Score:" + desc.calculateScore());
    }
}

