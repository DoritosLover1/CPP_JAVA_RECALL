#pragma once
#include <string>
#include <vector>
#include <iostream>

class Student {
private:
    std::string name{ "" };
    int age{ 0 };
    std::vector<int> grades{};

public:
    Student() = default;
    Student(const std::string& name, int age, const std::vector<int>& grades)
        : name(name), age(age), grades(grades) {
    }

    virtual ~Student() = default;

    void setName(const std::string& newName);
    void setAge(int newAge);
    void addGrade(int grade);

    std::string getName() const;
    int getAge() const;
    const std::vector<int>& getGrades() const;

    double calculateAverage() const;
    void printInfo() const;
};