#pragma once
#include <string>
#include <iostream>

class Person
{
protected:
	std::string first_name{ "" };
	std::string last_name{ "" };
	int age{ 0 };
	std::string email{ "" };
	std::string phone{ "" };
public:
	Person(const std::string& given_first_name, const std::string& given_last_name, int given_age, const std::string& given_email, const std::string& given_phone)
		: first_name(given_first_name), last_name(given_last_name), age(given_age), email(given_email), phone(given_phone) {
	}
	virtual ~Person() = default;

	// Bunu friend diye tanýmlamadým diye fonksyion gibi çaðrýlýyor 
	virtual std::ostream& operator<<(std::ostream& os) const = 0;

	void setFirstName(const std::string& given_first_name);
	void setLastName(const std::string& given_last_name);
	void setAge(int given_age);
	void setEmail(const std::string& given_email);
	void setPhone(const std::string& given_phone);
};

