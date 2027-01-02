abstract class CloudResource 
{
    private int resourceId;
    private String resourceName;
    private int usageHrs;
    private boolean isActive;
    
    CloudResource(int resourceId,String resourceName,int usageHrs)
    {
        if(resourceId <= 0)
        {
            throw new IllegalArgumentException("Resource ID must be positive");
        }
        if(resourceName == null || resourceName.isBlank())
        {
            throw new IllegalArgumentException("Resource name cannot be empty or null");
        }
        
        if(usageHrs <= 0)
        {
            throw new IllegalArgumentException("Usage Hours must be positive");
        }
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.usageHrs = usageHrs;
        this.isActive = false;
    }
    
    void startResource()
    {
        if(isActive)
        {
            throw new IllegalStateException("Cloud resource is already started");
        }
        isActive = true;
        System.out.println("Cloud Resources started Successfully");
    }
    
    void stopResource()
    {
        if(!isActive)
        {
            throw new IllegalStateException("Cloud resource is not started");
        }
        isActive = false;
        System.out.println("Cloud Resources Stopped Successfully");
    }
    
    void checkResourceStatus()
    {
         if(!isActive)
        {
            throw new IllegalStateException("Cloud resource is not started");
        }
    }
    
    abstract void calculateCost();
    
    void getResourceDetails()
    {
        System.out.println("Resource ID: " + resourceId);
        System.out.println("Resource Name: " + resourceName);
        System.out.println("Usage Hours: " + usageHrs);
    }
    
    int getHours()
    {
        return usageHrs;
    }
    
}

class VirtualMachine extends CloudResource
{
    VirtualMachine(int resourceId,String resourceName,int usageHrs)
    {
        super(resourceId,resourceName,usageHrs);
    }
    
    @Override
    void calculateCost()
    {
        checkResourceStatus();
        System.out.println("Total cost: " + getHours() * 10);
    }
}


class CloudStorage extends CloudResource
{
    CloudStorage(int resourceId,String resourceName,int usageHrs)
    {
        super(resourceId,resourceName,usageHrs);
    }
    
    @Override
    void calculateCost()
    {
        checkResourceStatus();
        System.out.println("Total cost: " + getHours() * 5);
    }
}

class CloudDatabase extends CloudResource
{
    CloudDatabase(int resourceId,String resourceName,int usageHrs)
    {
        super(resourceId,resourceName,usageHrs);
    }
    
    @Override
    void calculateCost()
    {
        checkResourceStatus();
        System.out.println("Total cost: " + getHours() * 15);
    }
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("-------Virtual Maching------");
        CloudResource virtual = new VirtualMachine(101,"AWS EC2",10);
        virtual.startResource();
        virtual.getResourceDetails();
        
        virtual.calculateCost();
        virtual.stopResource();
        
        System.out.println();
       System.out.println("-------Cloud Storage------");

        
        CloudResource storage = new CloudStorage(101,"AWS S3",20);
        storage.startResource();
        storage.getResourceDetails();
        storage.calculateCost();
        storage.stopResource();
        
        
        System.out.println();
       System.out.println("-------Cloud Database------");
        
        CloudResource database = new CloudDatabase(101,"AWS S3",5);
        database.startResource();
        database.getResourceDetails();
        database.calculateCost();
        database.stopResource();
        
        
        
    }
}
