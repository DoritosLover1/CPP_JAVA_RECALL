#include <iostream>
#include "Student.h"
#include "StudentManager.h"

int main()
{
Student st = Student("John Doe", 20, { 85, 90, 32 });
Student st2 = Student("John Doe", 21, { 82, 76, 78 });
Student st3 = Student("John Doe", 26, { 80, 32, 45 });

std::unique_ptr<StudentManager> manager = std::make_unique<StudentManager>();
manager->addStudent(1, st);
manager->addStudent(2, st2);
manager->addStudent(3, st3);

manager->printAllStudents();

return 0;
}
