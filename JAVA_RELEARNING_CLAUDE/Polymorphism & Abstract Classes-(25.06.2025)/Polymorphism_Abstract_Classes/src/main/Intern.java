package main;

public final class Intern extends Employee {
	public Intern(String name, int id, int salary) {
		super(name, id, salary);
	}

	@Override
	public void displayDetails() {
		System.out.println("Intern: " + name+ " ,ID: "+ id + " ,Salary: "+ salary);
	}
}
