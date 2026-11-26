# FinalProject

## Project Description
This is a Book Application system built in Java.

It uses and stores two types of books: Printed books and Audiobooks. It allows users to:
- Add and store these books
- Display all the books
- Display all book genres
- Search through books by: author, title, genre, or booktype
- Sort through books by: title, author, cost
- Display statistics for all books
- Display statistics for PrintedBook and AudioBook respectively
- Save books to file
- Load books from file

## How to run program
To run the program download the whole directory and load it into an intelliJ project. Then click run with the main.java file open

## Design Explanations

I started with the book interface defining the base methods required 

AbstractBook is the class that holds the main logic and data for the program. It stores the whole BookList as an ArrayList of type AbstractBook, an ArrayList containing all the genres, and a LinkedList containing the last 6 books. I designed it this way because to me AbstractBook is supposed to be the template for the other inherited classes. Due to this it makes sense for all the logic and data to be here where the inherited classes can then inherit this logic. If for example we wanted to add another type of book later all the neccessary logic is already implemented and that new class would only need to inherit the AbstractBook class. 

I also created two constructors (Overloading) for each class, one with the cost variable and one without. When getting user input for creating a book it didn't make sense to ask them for the books cost since it would be calculated by our program. On the other side however when loading book data from a file the book cost is precalculated and needs to be inputted into the class object directly. So I made a constructor for each case, when loading from a file it uses the cost directly and when inputted from the program it creates the book object then calculates the cost and sets the cost variable.