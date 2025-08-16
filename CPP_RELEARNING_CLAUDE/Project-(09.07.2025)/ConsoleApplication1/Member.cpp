#include "Member.h"

std::ostream& Member::operator<<(std::ostream& os) const
{
	os <<"Member Name: " << this->first_name << " " << this->last_name << "Member Age: "<< this->age << "Member Phone: " << this->phone 
		<< "Member Email: " << this->email << ", Member ID: " << this->member_id << ", Membership Type: " << this->membership_type;
	return os;
}

void Member::setMemberId(int given_member_id)
{
	this->member_id = given_member_id;
}

void Member::setMembershipType(const std::string& given_membership_type)
{
	this->membership_type = given_membership_type;
}
