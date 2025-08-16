package main;

public abstract sealed class Employee permits FullTimeEmployee, PartTimeEmployee, ContractEmployee, Intern {
	protected String name= "";
	protected int id = 0;
	protected int salary = 0;
	
	public Employee(String name, int id, int salary) {
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	
	public abstract void displayDetails();
}
