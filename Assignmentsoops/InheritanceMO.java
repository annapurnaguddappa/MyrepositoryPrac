package Assignmentsoops;

 class Vechicle
{
	void fuelType()
	    {
	        System.out.println("Runs on fuel");
	    }
	}

	class ElectricCar extends Vechicle
	{
	    void fuelType()
	    {
	        System.out.println("Runs on electricity");
	    }
	}

	public  class InheritanceMO
	{
	    public static void main(String[] args)
	    {
	    	Vechicle v = new Vechicle();
	        ElectricCar e = new ElectricCar();

	        v.fuelType();
	        e.fuelType();
	    }
	}


