# String Analyzer Tool
The String Analyzer Tool is a Java-based web application developed as part of the Object Oriented Programming using Java (MMC103) course at RNS Institute of Technology. It provides a simple web interface to perform various string manipulation and analysis operations in real-time.


# Project Overview
This project implements a custom Java HTTP server to handle user requests through a web interface. It processes string data to provide analytical insights, bridging the gap between theoretical Java concepts and practical web application development.


# Core Features

1. Length Calculation: Determines the total number of characters in a string.
2. Word Count: Identifies and counts the number of words.
3. Palindrome Check: Verifies if a string reads the same forwards and backwards.
4. Linguistic Analysis: Specifically counts the number of vowels and consonants.
5. Case Conversion: Transforms strings into uppercase or lowercase.
6. String Manipulation: Includes features to reverse and trim strings.


# Technical Stack

Language: Java (JavaSE-17)
Web Server: com.sun.net.httpserver
IDE: Eclipse
Architecture: Modular design with separated logic and utility classes.

# System Modules

1. SimpleJavaWeb: The main entry point that initializes the HTTP server on port 8080 and manages web requests.

2. StringAnalyzer: Contains the core logic for length, case conversion, and palindrome detection.

3. StringUtilities: Provides static utility methods for vowel/consonant counting and string reversal.

# Installation and Setup

Clone the repository:

Bash
git clone <your-repository-url>

# Compile the source: Ensure you are in the project root and compile the Java files:

Bash
javac -d bin src/simpleJavaWeb/*.java
Run the application:

Bash
java -cp bin simpleJavaWeb.SimpleJavaWeb
Access the tool: Open your browser and navigate to http://localhost:8080.

# Contributors

Jyothiswaroopa CH (1RN25MC045)
K Harini (1RN25MC046)
Kapil G Rathan (1RN25MC047)
Karthik K (1RN25MC048)