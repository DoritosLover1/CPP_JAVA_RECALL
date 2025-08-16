#pragma once  
#include "Item.h" 
#include <iostream>

class Book : public Item
{
protected:
    int ISBN{ 0 };
public:  
    Book(const int& given_id, const std::string& given_name, const std::string& given_type, const std::string& given_author, const std::string& given_publisher, const int& given_ISBN)
        : Item(given_id, given_name, given_type, given_author, given_publisher), ISBN(given_ISBN) {
        std::cout << "Creation is done.\n";
		std::cout << "---------------Information About Book---------------- \n";
		std::cout << this << std::endl;
    }
	~Book() override = default;

    // Bunu friend diye tanýmlamadým diye fonksyion gibi çaðrýlýyor 
    std::ostream& operator<<(std::ostream& os)const override;
    int getISBN() const;
    void setISBN(const int& given_ISBN);
};
