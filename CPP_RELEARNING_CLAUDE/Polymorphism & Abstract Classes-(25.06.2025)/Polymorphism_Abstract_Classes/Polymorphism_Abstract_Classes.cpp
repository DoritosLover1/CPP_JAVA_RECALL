#include <iostream>
#include <vector>

using namespace std;

class Employee {
protected:
    std::string name;
    short int id;
    short int salary;
public:
    virtual ~Employee() = default;

    Employee(const std::string& name, short int id, short int salary) : name(name), id(id), salary(salary) {}
    virtual void print() const = 0;

};

class FullTimeEmployee : public Employee {
public:
    FullTimeEmployee(const std::string& name, short int id, short int salary) : Employee(name, id, salary) {}
    void print() const override {
        cout << "Full Time Employee: " << name << ", ID: " << id << ", Salary: " << salary << endl;
    }
};

class PartTimeEmployee : public Employee {
public:
    PartTimeEmployee(const std::string& name, short int id, short int salary) : Employee(name, id, salary) {}
    void print() const override {
        cout << "Part Time Employee: " << name << ", ID: " << id << ", Salary: " << salary << endl;
    }
};

class Intern : public Employee {
public:
    Intern(const std::string& name, short int id, short int salary) : Employee(name, id, salary) {}
	void print() const override {
		cout << "Intern: " << name << ", ID: " << id << ", Salary: " << salary << endl;
	}
};

class Contractor : public Employee {
public:
    Contractor(const std::string& name, short int id, short int salary): Employee(name, id, salary) {}
	void print() const override {
		cout << "Contractor: " << name << ", ID: " << id << ", Salary: " << salary << endl;
	}
};

int main()
{
    vector<unique_ptr<Employee>> employees;
    employees.push_back(make_unique<FullTimeEmployee>("Ali", 1, 15000));
    employees.push_back(make_unique<PartTimeEmployee>("Sara", 2, 8000));
    employees.push_back(make_unique<Intern>("John", 3, 10000));
    employees.push_back(make_unique<Contractor>("Mike", 4, 12000));

    cout << "=== Employee List ===" << endl;
    for (const auto& emp : employees) {
        emp->print();
    }
}

