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

## Video Link

https://drive.google.com/drive/folders/1HXQVPsxBZMTptM7zEVkJylp9hlNpnnWD?usp=sharing

## Design Explanations

I started with the book interface defining the base methods required. I purposely tried to keep it as minimal as possible since it just defines a set of functions needed for the other classes. I tried keeping the static book collections here but then when I tried looping through the books to get the genres or costs I had to add getters to the interface as well. Since I already had most of the logic in AbstractBook it made more sense to keep the data there as well. It also felt weird to keep data in the interface. 

Next is AbstractBook, this is the class that holds the main logic and data for the program. It stores the whole BookList as an ArrayList of type AbstractBook, an ArrayList containing all the genres, and a LinkedList containing the last 6 books. I designed it this way because to me AbstractBook is supposed to be the template for the other inherited classes. Due to this it makes sense for all the logic and data to be here where the inherited classes can then inherit this logic. If for example we wanted to add another type of book later all the neccessary logic is already implemented and that new class would only need to inherit the AbstractBook class. To make the data stay the same throughout the program I made these 3 lists static and all associated methods using them static as well. This lets the data be saved throughout the program and ensures that we dont need an AbstractBook object to access the data. 

I also created two constructors (Overloading) for each class, one with the cost variable and one without. When getting user input for creating a book it didn't make sense to ask them for the books cost since it would be calculated by our program. On the other side however when loading book data from a file the book cost is precalculated and needs to be inputted into the class object directly. So I made a constructor for each case, when loading from a file it uses the cost directly and when inputted from the program it creates the book object then calculates the cost and sets the cost variable. I could've made it so that the cost is calculated each time in the constructor but that would make extra calculations that we don't need since we already have the data. The other option would be to have the cost be calculated in main before making the object but I wanted main to be just the menu and keep the logic within the actual classes with the rest of the program logic.

Next are the two other classes PrintedBook and AudioBook. These just contain class specific logic for a printed book and an audiobook and also the LinkedList containing the last 3 books for each category. It also overrides the getCost method to calculate its own cost so in AbstractBook with the getTotalCost method it uses each classes getCost method allowing us to make one loop to calculated invidual costs for each type of book. They also extend the AbstractBook toString method to print the book details. I was debating overriding it but then I thought since they share a lot of the same features it makes more sense to have AbstractBook have the generic toString and these two classes to just add the type specific fields like Pages and Duration.

Lastly for the main class I wanted this to be just menu items and not any logic. I was debating keeping the book data here but it made more sense to keep it as just the menu so that the code is more together in a unit. If I wanted to later make a gui application the logic would be the same and I would only need to make ui logic and not have to worry about the program logic as well which seems to be best practice for APIS and stuff. 