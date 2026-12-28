abstract class Product 
{
    private int productId;
    private String prodName;
    private int price;
    private int quantity;
    private boolean isAvailable;
    
    Product(int productId,String prodName,int price,int quantity)
    {
        if(quantity < 0)
        {
            throw new IllegalArgumentException("Purchase quantity must be positive");
        }
        if(productId < 0)
        {
            throw new IllegalArgumentException("Product ID must be positive");
        }
        if(prodName == null || prodName.isBlank())
        {
            throw new IllegalArgumentException("Product Name cannot be empty");
        }
        
        if(price < 0)
        {
           throw new IllegalArgumentException("Product Price should not be negative"); 
        }
        this.productId = productId;
        this.prodName = prodName;
        this.price = price;
        this.quantity = quantity;
        this.isAvailable = false;
    }
    
    int purchaseProduct(int qnt)
    {
        if(qnt < 0)
        {
            throw new IllegalArgumentException("Purchase quantity must be positive");
        }
        if(qnt > quantity)
        {
            throw new IllegalArgumentException("Insufficient Stock");
        }
        quantity -= qnt;
        return quantity;
    }
    
    int restoreProduct(int qnt)
    {
        if(qnt <= 0)
        {
           throw new IllegalArgumentException("Restock quantity must be positive");  
        }
        quantity += qnt;
        return quantity;
    }
    
    int getPrice()
    {
        return price;
    }
    
    abstract double calculateFinalPrice(int qnt);
    
    void displayProductDetails()
    {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + prodName);
        System.out.println("Product Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Product Availability: " + (isAvailable ? "Available" : "Not Available"));
    }
}

class Electronics extends Product 
{
    private int warrantyYears;
    Electronics(int productId,String prodName,int price,int quantity,int warrantyYears)
    {
        super(productId,prodName,price,quantity);
        if(warrantyYears < 0)
        {
            throw new IllegalArgumentException("Warranty Years cannot be negative");
        }
        this.warrantyYears = warrantyYears;
    }
    
    double calculateFinalPrice(int qnt)
    {
        return getPrice() * qnt * 1.18;
    }
    
}

class Clothing extends Product 
{
    private String size;
    
    Clothing(int productId,String prodName,int price,int quantity,String size)
    {
        super(productId,prodName,price,quantity);
        if(size == null || size.isBlank() || !(size.equalsIgnoreCase("S") || 
        size.equalsIgnoreCase("M") || size.equalsIgnoreCase("L") || size.equalsIgnoreCase("XL")))
        {
            throw new IllegalArgumentException("Invalid Clothing size");
        }
        this.size = size;
    }
    
    double calculateFinalPrice(int qnt)
    {
        double disc = 0.0;
        if(qnt >= 3)
        {
          disc = getPrice() * qnt * 0.10;  
        }
        double total = (getPrice() * qnt) - disc;
        return total;
        
    }
    
}

class Groceries extends Product 
{
    private boolean isPerishable;
    Groceries(int productId,String prodName,int price,int quantity,boolean isPerishable)
    {
        super(productId,prodName,price,quantity);
        this.isPerishable = isPerishable;
    }
    
     double calculateFinalPrice(int qnt)
     {
        double disc = 0.0;
        if(qnt >= 5)
        {
          disc = getPrice() * qnt * 0.05;  
        }
        double total = (getPrice() * qnt) - disc;
        return total;
    }
}


class Main 
{
    public static void main(String[] args)
    {
        System.out.println("---------Purchasing Electronics Gadgets--------");
        System.out.println();
        Product elect = new Electronics(101,"Laptop",70000,1,4);
        elect.displayProductDetails();
        System.out.println("Final Price: " + elect.calculateFinalPrice(1));
        
        
        System.out.println();
         System.out.println("---------Purchasing Cloths - Shopping --------");
         System.out.println();

        Product cloth = new Clothing(102,"Kurtha",700,2,"M");
        cloth.displayProductDetails();
        System.out.println("Final Product Price: " + cloth.calculateFinalPrice(2));
        
        System.out.println();
        System.out.println("---------Grocery Shopping--------");
        System.out.println();
        
         Product groc = new Groceries(103,"Vegetables",150,3,true);
        groc.displayProductDetails();
        System.out.println("Final Product Price: " + groc.calculateFinalPrice(3));
    }
}
