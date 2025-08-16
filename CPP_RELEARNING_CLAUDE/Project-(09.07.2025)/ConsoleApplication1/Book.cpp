#include "Book.h"

std::ostream& Book::operator<<(std::ostream& os) const
{
    os << "Book: " << this->name << ", Type: " << this->type << ", ID: " << this->id
        << ",Author: " << this->author << ",Publisher: " << this->publisher << ", ISBN: " << this->ISBN;
    return os;
}

int Book::getISBN() const
{
    return this->ISBN;
}

void Book::setISBN(const int& given_ISBN)
{
	this->ISBN = given_ISBN;
	std::cout << "Changed ISBN to: " << this->ISBN << std::endl;
}