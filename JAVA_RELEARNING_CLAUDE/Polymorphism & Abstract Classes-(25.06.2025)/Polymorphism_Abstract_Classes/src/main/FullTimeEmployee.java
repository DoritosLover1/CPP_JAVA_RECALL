package main;

public final class FullTimeEmployee extends Employee {

	public FullTimeEmployee(String name, int id, int salary) {
		super(name, id, salary);
	}

	@Override
	public void displayDetails() {
		System.out.println("Full Time Employee: " + name+ " ,ID: "+ id + " ,Salary: "+ salary);
	}

}
