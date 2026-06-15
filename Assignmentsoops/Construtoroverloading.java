package Assignmentsoops;

public class Construtoroverloading 
{
	    int productId;
	    String productName;
	    double price;

	    /*// Default Constructor
	    Construtoroverloading()
	    {
	        System.out.println("Product Created");
	    }*/

	    // Parameterized Constructor
	    Construtoroverloading(int id, String name, double p)
	    {
	        productId = id;
	        productName = name;
	        price = p;
	    }

	    void displayProduct()
	    {
	        System.out.println(productId);
	        System.out.println(productName);
	        System.out.println(price);
	    }

	    public static void main(String[] args)
	    {
	       // Construtoroverloading p1 = new Construtoroverloading();

	        Construtoroverloading p2 = new Construtoroverloading(101, "Laptop", 50000);

	        p2.displayProduct();
	    }
	}


