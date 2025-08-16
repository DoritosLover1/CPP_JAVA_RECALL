#pragma once
#include <map>
#include <memory>
#include <vector>
#include "Item.h"
#include "Person.h"

class Library
{
private:
    std::map<std::shared_ptr<Item>, int> items;
    std::map<std::shared_ptr<Person>, std::vector<std::shared_ptr<Item>>> members;

public:
    Library() = default;
    ~Library() = default;

    void addItem(std::shared_ptr<Item> item, int borrowed = 0);
    void removeItem(std::shared_ptr<Item> item);

    void addMember(std::shared_ptr<Person> member);
    void removeMember(std::shared_ptr<Person> member);

    void borrowItem(std::shared_ptr<Item> item, std::shared_ptr<Person> member);
    void returnItem(std::shared_ptr<Item> item, std::shared_ptr<Person> member);

    const std::map<std::shared_ptr<Item>, int>& getItems() const;
};
