package main;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTimeEmployee("Ali", 1, 8000),
            new PartTimeEmployee("Ayşe", 2, 6000),
            new Intern("Zeynep", 3, 3000),
            new ContractEmployee("Mehmet", 4, 7000)
        };
        
        System.out.println("=== Employee List ===");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}