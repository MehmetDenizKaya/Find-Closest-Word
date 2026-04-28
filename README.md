# Trie Spell Checker & Suggester 🔍📖

A Java implementation of a **Trie (Prefix Tree)** data structure used for efficient word storage, searching, and autocomplete suggestions.

## 🚀 Features
- **Fast Search:** Check if a word exists in the dictionary in O(L) time where L is the length of the word.
- **Spell Checker:** Identifies misspelled words.
- **Autocomplete/Suggestions:** Provides up to 3 valid word suggestions based on a given prefix if the word is misspelled or incomplete.

## 🛠️ How it Works
1. The program loads a list of words from a `dictionary.txt` file.
2. Words are stored in a Trie structure where each node represents a character.
3. User enters a word through the terminal:
   - If the word exists, it returns "correct word".
   - If the word is missing, it suggests the top 3 potential matches.

## 🛠️ Requirements
- [Java Development Kit (JDK) 8+](https://www.oracle.com/java/technologies/downloads/)
- A `dictionary.txt` file in the project directory (one word per line).

## 🏃 How to Run
### Windows
Double-click `run.bat` or run in terminal:
```bash
javac *.java; java Main
```

## 📂 Project Structure
- `Main.java`: User interface and file loading.
- `Trie.java`: Trie data structure and suggestion logic.
- `Node.java`: Represents a single node in the Trie.
- `dictionary.txt`: The source dictionary for the program.
