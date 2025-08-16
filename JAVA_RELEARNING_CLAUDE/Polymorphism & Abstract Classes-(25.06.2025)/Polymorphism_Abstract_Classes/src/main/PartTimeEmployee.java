package main;

public final class PartTimeEmployee extends Employee {
	
	public PartTimeEmployee(String name, int id, int salary) {
		super(name, id, salary);
	}

	@Override
	public void displayDetails() {
		System.out.println("Part Time Employee: " + name+ " ,ID: "+ id + " ,Salary: "+ salary);
	}
}
