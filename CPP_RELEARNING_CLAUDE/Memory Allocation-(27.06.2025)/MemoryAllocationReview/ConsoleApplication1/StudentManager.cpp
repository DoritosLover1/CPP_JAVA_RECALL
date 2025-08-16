#include "StudentManager.h"
#include <algorithm>

void StudentManager::addStudent(int id, std::unique_ptr<Student> student) {
    if (findStudent(id) != nullptr) {
        std::cout << "Student with ID " << id << " already exists!" << std::endl;
        return;
    }

    this->students.push_back(std::make_pair(id, std::move(student)));
    std::cout << "Student added successfully." << std::endl;
}

bool StudentManager::removeStudent(int id) {
    auto it = std::remove_if(this->students.begin(), this->students.end(),
        [id](const std::pair<int, std::unique_ptr<Student>>& student) {
            return student.first == id;
        });

    if (it != this->students.end()) {
        this->students.erase(it, this->students.end());
        std::cout << "Student removed successfully." << std::endl;
        return true;
    }

    std::cout << "Student with ID " << id << " not found." << std::endl;
    return false;
}

Student* StudentManager::findStudent(int id) const {
    for (const auto& student : this->students) {
        if (student.first == id) {
            return student.second.get(); 
        }
    }
    return nullptr;
}

void StudentManager::printAllStudents() const {
    if (this->students.empty()) {
        std::cout << "No students to display." << std::endl;
        return;
    }

    for (const auto& student : this->students) {
        std::cout << "ID: " << student.first << std::endl;
        student.second->printInfo();
        std::cout << "------------------------" << std::endl;
    }
}

size_t StudentManager::getStudentCount() const {
    return this->students.size();
}