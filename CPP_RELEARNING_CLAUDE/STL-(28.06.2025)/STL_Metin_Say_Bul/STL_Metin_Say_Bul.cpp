#include <iostream>
#include <fstream>
#include <string>
#include <map>
#include <set>
#include <vector>
#include <algorithm> 

using namespace std;

int main()
{
   string line{ "" };
   ifstream inputFile("input.txt");
   map<string, int> wordCount;
   set<string> uniqueWords;

   try {
       if (!inputFile.is_open())
       {
           throw runtime_error("Could not open the file.");
       }

       while (getline(inputFile, line))
       {
           wordCount[line]++;
       }
       inputFile.close();
   }
   catch (const runtime_error& e)
   {
       cerr << "Error: " << e.what() << endl;
       return 1;
   }

   /*
   * Code is corret, or not? Check the output.
   * for (const auto& pair : wordCount)
   * {
   *     cout << pair.first << " " << pair.second << endl;
   * }
   */

   // Find unique words - 65
   {
       map<string, int>::iterator it = wordCount.begin();
       while (it != wordCount.end())
       {
           if (it->second == 1)
           {
               uniqueWords.insert(it->first);
           }
           it++;
       }
       for (const auto& word : uniqueWords)
       {
           cout << word << endl;
       }
   }

   // Find the most frequent words
   {
       std::vector<std::string> mostFrequentWords;
       int maxCount = 0;

       for (const auto& pair : wordCount) {
           if (pair.second > maxCount) {
               maxCount = pair.second;
               mostFrequentWords.push_back(pair.first);
           }
           else if (pair.second == maxCount) {
               mostFrequentWords.push_back(pair.first);
           }
       }
       if (mostFrequentWords.empty()) {
           cout << "Sorry dough there is an empty box T_T" << endl;
       }
       else {
           std::cout << "The most frequent words" << endl;
           for (const auto& word : mostFrequentWords) {
               cout << word << endl;
           }
       }
   }

   return 0;
}
