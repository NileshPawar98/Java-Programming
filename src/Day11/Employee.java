package Day11;

public class Employee {

	String name;
	int salary;

	Employee(String name, int salary) 
	{
		this.name = name;
		this.salary = salary;
	}

	public void compareSalary(Employee e)
	{
		if(this.salary > e.salary)
		{
			System.out.println("Higher");
		}else if(this.salary < e.salary)
		{
			System.out.println("Lower");
		}
		else
		{
			System.out.println("Equal");
		}
		
	}

	public static void main(String[] args) {

		Employee ep1 = new Employee("Akash", 30000);
		Employee ep2 = new Employee("Rahul", 250000);
		
		//ep1.compareSalary(ep2);
		ep2.compareSalary(ep1);
		
		
	}

}
