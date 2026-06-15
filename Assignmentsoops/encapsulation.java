package Assignmentsoops;

public class encapsulation
{
	    // Private variables
	    private int empId;
	    private String empName;
	    private double salary;

	    // Setter methods
	    public void setEmpId(int id)
	    {
	        empId = id;
	    }

	    public void setEmpName(String name)
	    {
	        empName = name;
	    }

	    public void setSalary(double sal)
	    {
	        salary = sal;
	    }

	 /*   // Getter methods
	    public int getEmpId()
	    {
	        return empId;
	    }

	    public String getEmpName()
	    {
	        return empName;
	    }

	    public double getSalary()
	    {
	        return salary;
	    }*/

	    // Method to display details
	    public void displayDetails()
	    {
	        System.out.println("Employee ID: " + empId);
	        System.out.println("Employee Name: " + empName);
	        System.out.println("Salary: " + salary);
	    }

	    public static void main(String[] args)
	    {
	    	encapsulation e = new encapsulation();

	        
	        e.setEmpId(101);
	        e.setEmpName("Annapurna");
	        e.setSalary(50000);
	        
	        e.displayDetails();
	    }
	}