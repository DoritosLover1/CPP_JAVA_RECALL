package main;

public final class ContractEmployee extends Employee {
	public ContractEmployee(String name, int id, int salary) {
		super(name, id, salary);
	}

	@Override
	public void displayDetails() { 
		System.out.println("Contract Employee: " + name+ " ,ID: "+ id + " ,Salary: "+ salary);
	}
}
