package com.pluralsight;

import com.pluralsight.models.Book;
import com.pluralsight.ui.Console;

public class Main {
    static void main() {
        //initialize the book inventory
        Book[] books = new Book[20];
        //register books one by one
        books[0] = new Book(1, "978-3-16-148410-0","Kite Runner", false,"");
        books[1] = new Book(2, "978-3-16-148410-1","A Thousand Splendid Suns", false,"");
        books[2] = new Book(3, "978-3-16-148410-2","The Mountain Echoed", false,"");
        books[3] = new Book(4, "978-3-16-148410-3","The Four Winds", false,"");
        books[4] = new Book(5, "978-3-16-148410-4","The Women", false,"");
        books[5] = new Book(6, "978-3-16-148410-5","The Things We Leave Unfinished", false,"");
        books[6] = new Book(7, "978-3-16-148410-6","Game Of Thrones", false,"");
        books[7] = new Book(8, "978-3-16-148410-7","A Clash Of Kings", false,"");
        books[8] = new Book(9, "978-3-16-148410-8","A Storm Of Swords", false,"");
        books[9] = new Book(10, "978-3-16-148410-9","A Feast For Crows", true,"Sahar");
        books[10] = new Book(11, "978-3-16-148411-0","A Dance With Dragons", false,"");
        books[11] = new Book(12, "978-3-16-148411-1","Little Women", false,"");
        books[12] = new Book(13, "978-3-16-148411-2","Pride and Prejudice", false,"");
        books[13] = new Book(14, "978-3-16-148411-3","Anne of Green Gables", false,"");
        books[14] = new Book(15, "978-3-16-148411-4","Anne of Avonlea", false,"");
        books[15] = new Book(16, "978-3-16-148411-5","Anne of the Island", false,"");
        books[16] = new Book(17, "978-3-16-148411-6","Me Before You", false,"");
        books[17] = new Book(18, "978-3-16-148411-7","Shield of Sparrows", false,"");
        books[18] = new Book(19, "978-3-16-148411-8","A Man Named Otto", false,"");
        books[19] = new Book(20, "978-3-16-148411-9","We were Liars", false,"");

String mainMenuPrompt = """
        1. Show Available Books
        2. Show Checked Out Books
        3. Exit
        """;
// start the loop for main menu
     int command;
     do {
         command = Console.promptForInt(mainMenuPrompt);
         switch (command){
             case 1:
                 showAvailable(books);
                 break;
             case 2:
                 showCheckedOut(books);
                 break;
             case 3:
                 break;
             default:
                 System.out.println("Invalid Command! Please Try Again. ");
         }
     }while (command!=3);

    }

  
    //shows available books and has a menu to check out books
    private static void showAvailable(Book[] books) {
        //print header row once before the loop
        System.out.printf("%-10s %-23s %-35s\n","ID", "ISBN", "TITLE");
        System.out.println("-----------------------------------------------------------------------------------");

        //loop through and print all available books with their id, isbn adn title
        for(int i = 0 ; i < books.length ; i++){
            if (!books[i].isCheckedOut()){
                Book qualifiedBook = books[i];

                System.out.printf("%-10d %-23s %-35s\n", qualifiedBook.getId(),qualifiedBook.getIsbn(),qualifiedBook.getTitle());}
        }
        String command;
        //lets user check a book out
        do {
            command = Console.promptForString("""
                    Enter C to Check out a Book:
                    Enter X to Go Back To Main Menu
                    """).toUpperCase();
            switch (command){
                case "C":
                    int bookId = Console.promptForInt("Enter the id: ");
                    String name = Console.promptForString("Enter Your Name: ");
                    books[bookId-1].checkOut(name);
                    break;
                case "X":
                    break;
                default:
                    System.out.println("Invalid Command! Please Try Again. ");
            }
        }while (!command.equalsIgnoreCase("X"));

    }

    // Shows checked out books and lets user return books
    private static void showCheckedOut(Book[] books) {
        //print header row once before the loop
        System.out.printf("%-10s %-23s %-35s %-15s \n","ID", "ISBN", "TITLE", "CHECKED OUT TO");
        System.out.println("-----------------------------------------------------------------------------------");
        //Shows checked out books
        for (int i =0 ;i<books.length;i++){
            if(books[i].isCheckedOut()){
                Book qualifiedBook = books[i];
                System.out.printf("%-10d %-23s %-35s %-15s \n", qualifiedBook.getId(),qualifiedBook.getIsbn(),qualifiedBook.getTitle(),qualifiedBook.getCheckedOutTo());}
        }
        String command;
        //lets user return books
        do {
            command =Console.promptForString("""
                    Enter C to Check In a Book:
                    Enter X to Go Back To The Home Screen
                    """).toUpperCase();
            switch (command){
                case "C":
                    int bookId = Console.promptForInt("Enter the id ");
                    books[bookId-1].checkIn();
                    break;
                case "X":
                    break;
                default:
                    System.out.println("Invalid Command! Please Try Again. ");
            }
        }while (!command.equalsIgnoreCase("X"));
    }






}
