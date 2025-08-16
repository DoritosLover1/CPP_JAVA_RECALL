#pragma once
#include "Person.h"

class Member : public Person
{
protected:
	int member_id{ 0 };
	std::string membership_type{ "" };
public:
	Member(const std::string& given_first_name, const std::string& given_last_name, int given_age, const std::string& given_email, const std::string& given_phone, int given_member_id, const std::string& given_membership_type)
		: Person(given_first_name, given_last_name, given_age, given_email, given_phone), member_id(given_member_id), membership_type(given_membership_type) {
		std::cout << "Creation is done.\n";
		std::cout << "---------------Information About Member---------------- \n";
		std::cout << this << std::endl;
	}

	~Member() override = default;
	std::ostream& operator<<(std::ostream& os) const override;

	void setMemberId(int given_member_id);
	void setMembershipType(const std::string& given_membership_type);
};

