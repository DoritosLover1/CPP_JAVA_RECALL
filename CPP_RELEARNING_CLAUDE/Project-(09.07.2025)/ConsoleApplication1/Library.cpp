#include "Library.h"
#include <algorithm>

void Library::addItem(std::shared_ptr<Item> item, int borrowed)
{
    items[item] = borrowed;
}

void Library::removeItem(std::shared_ptr<Item> item)
{
    items.erase(item);
}

void Library::addMember(std::shared_ptr<Person> member)
{
    members[member] = {};
}

void Library::removeMember(std::shared_ptr<Person> member)
{
    members.erase(member);
}

void Library::borrowItem(std::shared_ptr<Item> item, std::shared_ptr<Person> member)
{
    auto it = items.find(item);
    if (it != items.end() && it->second == 0) {
        it->second = 1;
        members[member].push_back(item);
    }
}

void Library::returnItem(std::shared_ptr<Item> item, std::shared_ptr<Person> member)
{
    auto it = items.find(item);
    if (it != items.end() && it->second == 1) {
        it->second = 0;
        auto& borrowedItems = members[member];
        borrowedItems.erase(
            std::remove(borrowedItems.begin(), borrowedItems.end(), item),
            borrowedItems.end()
        );
    }
}

const std::map<std::shared_ptr<Item>, int>& Library::getItems() const
{
    return items;
}
