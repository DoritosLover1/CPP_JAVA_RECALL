#pragma once
#include <string>

class Item
{
protected:
	int id{0};
	std::string name{""};
	std::string type{""};
	std::string author{""};
	std::string publisher{""};
public:
	Item(const int& given_id, const std::string& given_name, const std::string& given_type, const std::string& given_author, const std::string& given_publisher)
	: id(given_id), name(given_name), type(given_type), author(given_author), publisher(given_publisher){}
	virtual ~Item() = default;

	// Bunu friend diye tanýmlamadým diye fonksyion gibi çaðrýlýyor 
	virtual std::ostream& operator<<(std::ostream& os) const = 0;

	void setId(const int& given_id);
	void setName(const std::string& given_name);
	void setType(const std::string& given_type);
	void setAuthor(const std::string& given_author);
	void setPublisher(const std::string& given_publisher);
};

