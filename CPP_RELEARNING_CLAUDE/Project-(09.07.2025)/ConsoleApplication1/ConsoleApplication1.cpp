#include <iostream>
#include <memory>
#include "Library.h"
#include "Book.h"

int main()
{
    std::unique_ptr<Library> library = std::make_unique<Library>();

    library->addItem(std::make_shared<Book>(1, "1984", "Dystopian", "George Orwell", "Secker & Warburg", 1234567890));
    library->addItem(std::make_shared<Book>(2, "To Kill a Mockingbird", "Fiction", "Harper Lee", "J.B. Lippincott & Co.", 9876543210));
    library->addItem(std::make_shared<Book>(3, "The Great Gatsby", "Classic", "F. Scott Fitzgerald", "Charles Scribner's Sons", 1122334455));
    library->addItem(std::make_shared<Book>(4, "The Call of The Wild", "Adventure", "Jack London", "Macmillan", 5566778899));

    for (const auto& [itemPtr, borrowed] : library->getItems()) {
        // Bunu friend diye tanımlamadım diye fonksyion gibi çağrılıyor. Bunu friend yapınca << *itemPtr çalışacak.
        itemPtr->operator<<(std::cout);
        std::cout << " - Borrowed: " << (borrowed ? "Yes" : "No") << "\n";
    }
}
