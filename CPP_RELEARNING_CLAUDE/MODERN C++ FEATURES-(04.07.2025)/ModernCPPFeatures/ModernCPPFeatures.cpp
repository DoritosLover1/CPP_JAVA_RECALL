#include <iostream>
#include <map>
#include <vector>
#include <algorithm>

void autoExample_FileProccessing() {
    std::map<std::string, std::vector<double>> studentGrades;
	studentGrades["Alice"] = { 85.5, 90.0, 78.0 };
	studentGrades["Bob"] = { 88.0, 92.5, 80.0 };

	for (auto it = studentGrades.begin(); it != studentGrades.end(); ++it) {
		auto& studentName = it->first;
		auto& studentGrades = it->second;

		auto sum = 0.0;
		for (const auto& grade : studentGrades) {
			sum += grade;
		}

		const auto average = sum / studentGrades.size();

		std::cout << studentName << " ortalaması: " << average << std::endl;
	}
}

struct Product {
	std::string name{ "" };
	double price{ 0.0 };
	int quantity{ 0 };
};
void rangeForExample_ShoppingCart() {
	std::vector <Product> cart = {
		{"Laptop", 215.5, 4},
		{"Mouse", 34, 42},
		{"Keyboard", 45.9, 23}
	};

	double totalPrice{ 0.0 };

	for (const auto& product : cart) {
		totalPrice += product.price * product.quantity;
		std::cout << "Ürün: " << product.name
			<< ", Fiyat: " << product.price
			<< ", Miktar: " << product.quantity
			<< std::endl;
	}
	std::cout << "Toplam Fiyat: " << totalPrice << std::endl;
}

void lambdaExample_EventSystem() {
	std::vector<int> numbers = { 1,2,3,4,5,6,7 };
	const int threshold = 5;

	auto showEvenNumbers = [&numbers]() {
		std::cout << "Even numbers: ";
		for (const auto& num : numbers) {
			if (num % 2 == 0) std::cout << num << " ";
		}
		std::cout << std::endl;
	};

	auto showNumbersAboveThreshold = [&numbers, threshold]() {
		std::cout << threshold << " below numbers: ";
		std::for_each(numbers.begin(), numbers.end(), [threshold](int n) {
			if (n > threshold) std::cout << n << " ";
			});
			std::cout << std::endl;
	};

	auto multiplyAll = [&numbers](int multiplier) {
		std::cout << multiplier << " multiplication with numbers: ";
		std::transform(numbers.begin(), numbers.end(), numbers.begin(), [multiplier](int n) {
			return n * multiplier; });
		for (const auto& num : numbers)	std::cout << num << " ";
	};
}

class Node {
public:
	int data;
	Node* next;
	Node(int value) : data(value), next(nullptr) {};
};
class SafeLinkedList {
private:
	Node* head;
public:
	SafeLinkedList() : head(nullptr) {}
	void add(int value) {
		Node* newNode = new Node(value);
		if (head == nullptr) {
			head = newNode;
		}
		else {
			Node* current = head;
			while (current->next != nullptr) {
				current = current->next;
			}
			current->next = newNode;
		}
	}
	void display() const{
		Node* current = head;
		while (current != nullptr) {
			std::cout << current->data << " ";
			current = current->next;
		}
		std::cout << "null\n";
	}
	virtual ~SafeLinkedList() {
		while (head != nullptr) {
			Node* temp = head;
			head = head->next;
			delete temp;
		}
	}
};
void nullptrExample_LinkedList() {
	SafeLinkedList list;
	list.add(10);
	list.add(20);
	list.add(30);
	list.display();
}

class FileBuffer {
private:
	std::vector<char> buffer;
	std::string fileName;
public:
	FileBuffer(const std::string& fname, size_t size) : fileName(fname), buffer(size, 0) {
		std::cout << "FileBuffer created for " << fileName << " with size " << size << std::endl;
	}

	FileBuffer(FileBuffer&& other) noexcept : fileName(std::move(other.fileName)), buffer(std::move(other.buffer)) {
		std::cout << "FileBuffer moved from " << other.fileName << " to " << fileName << std::endl;
	}

	FileBuffer& operator=(FileBuffer&& other) noexcept {
		if (this != &other) {
			fileName = std::move(other.fileName);
			buffer = std::move(other.buffer);
			std::cout << "Move assignment operator called for " << fileName << std::endl;
		}
		return *this;
	}

	virtual ~FileBuffer() {
		std::cout << "FileBuffer for " << fileName << " destroyed" << std::endl;
	}

	size_t getSize() const { return buffer.size(); }

	const std::string& getName() const { return fileName; }
};
FileBuffer createLargeBuffer(const std::string& name) {
	FileBuffer buf(name, 1000000);
	return buf;
}
void moveExample_FileManager() {
	std::cout << "\n=== MOVE SEMANTICS ÖRNEK ===\n";

	auto buffer1 = createLargeBuffer("large_file.txt");

	auto buffer2 = std::move(buffer1);
	std::cout << "Buffer1 boyut (move sonrası): " << buffer1.getSize() << "\n";
	std::cout << "Buffer2 boyut: " << buffer2.getSize() << "\n";
}

class Logger {
public:
	template<typename... Args>
	static void log(Args&&... args) {
		std::cout << "Log: ";
		logImpl(std::forward<Args>(args)...);
		std::cout << std::endl;
	}

	template<typename... Args>
	static void error(Args&&... args) {
		std::cout << "Error: ";
		logImpl(std::forward<Args>(args)...);
		std::cout << std::endl;
	}
private:
	static void logImpl() {
		// Base case for recursion
	}

	template<typename T, typename... Args>
	static void logImpl(T&& first, Args&&... rest) {
		std::cout << first << " ";
		logImpl(rest...);
	}
};
template<typename... Types>
class DataPack {
private:
	std::tuple<Types...> data;
public:
	DataPack(Types... args) : data(values...){}

	template<size_t Index>
	auto get() const {
		return std::get<Index>(data);
	}

	constexpr size_t size() const {
		return sizeof...(Types);
	}

	void printInfo() const {
		std::cout << "DataPack contains " << sizeof..(Types) << "elements\n";
	}
};
void variadicExample_Logger() {
	Logger::log("This is a log message", 42, 3.14, "with multiple types");
	Logger::error("This is an error message", "with string", 100);
	DataPack<int, double, std::string> pack(42, 3.14, "Hello");
	pack.printInfo();
	std::cout << "First element: " << pack.get<0>() << "\n";
	std::cout << "Second element: " << pack.get<1>() << "\n";
	std::cout << "Third element: " << pack.get<2>() << "\n";
}

constexpr int SCREEN_WIDTH = 1920;
constexpr int SCREEN_HEIGHT = 1080;
constexpr int PI = 3.14159;
constexpr int fibonacci(int n) {
	return n <= 1 ? n : fibonacci(n - 1) + fibonacci(n - 2);
}
constexpr double circleArea(double radius) {
	return PI * radius * radius;
}
constexpr unsigned int hash(const char* str, int h = 0) {
	return !str[h] ? 5381 : (hash(str, h + 1) * 33) ^ str[h];
}
class GameConfig {
public:
	static constexpr int MAX_PLAYERS = 4;
	static constexpr int GRID_SIZE = fibonacci(10);
	static constexpr double CIRCLE_AREA = circleArea(5.0);

	constexpr static const char* getConfigName(int type) {
		return	type == 1 ? "DEBUG" :
				type == 2 ? "RELEASE" :
				type == 3 ? "PROFILE" : "UNKNOWN";
	}
};
void constexprExample_GameConfig() {
	std::cout << "\n=== CONSTEXPR ÖRNEK ===\n";

	constexpr int maxPlayers = GameConfig::MAX_PLAYERS;
	constexpr int gridSize = GameConfig::GRID_SIZE;
	constexpr double area = GameConfig::CIRCLE_AREA;

	constexpr auto playerHash = hash("PLAYER");
	constexpr auto enemyHash = hash("ENEMY");

	std::cout << "Max Players: " << maxPlayers << "\n";
	std::cout << "Grid Size (Fibonacci): " << gridSize << "\n";
	std::cout << "Circle Area: " << area << "\n";
	std::cout << "Player Hash: " << playerHash << "\n";
	std::cout << "Enemy Hash: " << enemyHash << "\n";

	constexpr int arraySize = fibonacci(6);
	int gameBoard[arraySize] = {};
	std::cout << "Game board size: " << sizeof(gameBoard) / sizeof(int) << "\n";
}

int main()
{
	std::cout << "🚀 MODERN C++ ÖZELLİKLERİ - PRATIK ÖRNEKLER\n";
	std::cout << "==========================================\n";

	// Tüm örnekleri sırayla çalıştır
	autoExample_FileProccessing();
	rangeForExample_ShoppingCart();
	lambdaExample_EventSystem();
	nullptrExample_LinkedList();
	moveExample_FileManager();
	variadicExample_Logger();
	constexprExample_GameConfig();

	std::cout << "\n✅ Tüm örnekler tamamlandı!\n";
	std::cout << "\n💡 ÖZET:\n";
	std::cout << "• auto = Tip tahmin ustası\n";
	std::cout << "• range-for = Kolay dolaşım (const auto& kullan!)\n";
	std::cout << "• lambda = Mini fonksiyon fabrikası\n";
	std::cout << "• nullptr = Güvenli boş pointer\n";
	std::cout << "• move = Kopyalama yerine taşıma\n";
	std::cout << "• variadic = Sınırsız parametre\n";
	std::cout << "• constexpr = Compile-time süper güç\n";

	return 0;
}
