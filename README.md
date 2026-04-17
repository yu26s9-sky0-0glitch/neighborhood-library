# Neighborhood Library Application

## Description
The Neighborhood Library is a Java-based console application designed to manage a small library's inventory. Built on the "honor system," the app allows users to browse a collection of 20 books, check out available titles by providing their name, and return (check in) books they have finished reading.

This project demonstrates core Object-Oriented Programming (OOP) concepts, including encapsulation, array manipulation, and conditional logic.

## Features
- **Home Screen:** A simple navigation menu to view available books, viewed checked-out books, or exit.
- **Available Books Screen:** Displays ID, ISBN, and Title for all books currently in the library. Users can select a book by ID to check it out.
- **Checked Out Books Screen:** Displays which books are currently out and who has them. Users can "Check In" a book by entering its ID.
- **Dynamic Inventory:** Tracks book status (available vs. checked out) in real-time during the application session.
- **Input Validation:** Handles user commands and prompts through a dedicated Console utility.

## Technical Highlights
- **Language:** Java
- **Structure:** Follows Maven folder conventions for a professional development workflow.
- **Encapsulation:** Utilizes a `Book` model class with private properties, constructors, and specialized methods like `checkOut(name)` and `checkIn()`.
- **Formatting:** Uses `System.out.printf` to generate clean, tabular reports for a better user experience.
- **Looping Logic:** Employs `do-while` loops and `switch` statements to manage menu navigation.

## How to Run
1. Ensure you have the Java Development Kit (JDK) installed.
2. Clone this repository to your local machine.
3. Open the project in your preferred IDE (IntelliJ IDEA is recommended).
4. Run the `Main.java` file.


## Sample Inventory
The library comes pre-loaded with 20 titles, including:
- *The Kite Runner*
- *Game of Thrones*
- *A Man Named Otto*
- *Pride and Prejudice*
- ...and many more!

## Interesting Code Snippet
I implemented a formatting logic that ensures the library table stays aligned regardless of the title length:

```java
System.out.printf("%-10d %-23s %-35s %-15s \n", 
    book.getId(), 
    book.getIsbn(), 
    book.getTitle(), 
    book.getCheckedOutTo());