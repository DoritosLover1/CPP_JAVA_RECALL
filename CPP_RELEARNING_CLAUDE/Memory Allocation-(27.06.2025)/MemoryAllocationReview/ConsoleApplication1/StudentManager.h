#pragma once
#include <vector>
#include <memory>
#include <optional> 
#include "Student.h"

class StudentManager {
private:
    std::vector<std::pair<int, std::unique_ptr<Student>>> students;

public:
    StudentManager() = default;
    virtual ~StudentManager() = default;

    void addStudent(int id, std::unique_ptr<Student> student);
    bool removeStudent(int id);
    Student* findStudent(int id) const;
    void printAllStudents() const;
    size_t getStudentCount() const;
};