#include "Student.h"

void Student::setName(const std::string& newName) {
    this->name = newName;
}

void Student::setAge(int newAge) {
    this->age = newAge;
}

void Student::addGrade(int grade) {
    this->grades.push_back(grade);
}

std::string Student::getName() const {
    return this->name;
}

int Student::getAge() const {
    return this->age;
}

const std::vector<int>& Student::getGrades() const {
    return this->grades;
}

double Student::calculateAverage() const {
    if (grades.empty()) {
        return 0.0; 
    }

    double sum = 0;
    for (const auto& grade : this->grades) {
        sum += grade;
    }
    return sum / grades.size();
}

void Student::printInfo() const {
    std::cout << "Name: " << this->name << std::endl;
    std::cout << "Age: " << this->age << std::endl;
    std::cout << "Grades: ";
    for (const auto& grade : this->grades) {
        std::cout << grade << " ";
    }
    std::cout << std::endl;
    std::cout << "Average: " << calculateAverage() << std::endl;
}