#include "Person.h"

void Person::setFirstName(const std::string& given_first_name)
{
	this->first_name = given_first_name;
}
void Person::setLastName(const std::string& given_last_name)
{
	this->last_name = given_last_name;
}
void Person::setAge(int given_age)
{
	this->age = given_age;
}
void Person::setEmail(const std::string& given_email)
{
	this->email = given_email;
}
void Person::setPhone(const std::string& given_phone)
{
	this->phone = given_phone;
}
