import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Boolean to start or stop app
        boolean running = true;

        System.out.println("==========================================");
        System.out.println("   WELCOME TO THE BOOK APPLICATION CLI    ");
        System.out.println("==========================================");

        // Keep looping though options till user selects 0 and exits
        while (running) {
            // Print menu and get user input
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAddBook();
                case "2" -> handleDisplayAllBooks();
                case "3" -> handleNumberBooksPerGenre();
                case "4" -> handleSearchBooks();
                case "5" -> handleSortBooks();
                case "6" -> handleDisplayStatistics();
                case "7" -> handleDisplayPrintedStatistics();
                case "8" -> handleDisplayAudioStatistics();
                case "9" -> handleSaveToFile();
                case "10" -> handleLoadFromFile();
                case "11" -> {
                    running = false;
                    System.out.println("Exiting Book Application.");
                }
                // If no valid input is given then ask again until valid input is given
                default -> System.out.println("Invalid option. Please enter a number from 1 to 10.");
            }
        }
        scanner.close();
    }

    // Method ot print main menu
    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add a Book (Printed or Audio)");
        System.out.println("2. Display All Stored Books");
        System.out.println("3. Display All Book Genres");
        System.out.println("4. Search Books");
        System.out.println("5. Sort Books");
        System.out.println("6. Display All Book Statistics");
        System.out.println("7. Display PrintedBook Statistics");
        System.out.println("8. Display AudioBook Statistics");
        System.out.println("9. Save Books to File");
        System.out.println("10. Load Books from File");
        System.out.println("11. Exit");
        System.out.print("Enter your choice: ");
    }

    // Method to add book
    private static void handleAddBook() {
        System.out.println("\n--- ADD A NEW BOOK ---");
        int choice = getValidChoice("Select Book Type (1 = PrintedBook, 2 = AudioBook):\n", 1, 2);

        // Get title
        String title = getNonEmptyString("Enter Title: ", "Please enter a valid non-empty title");
        // Get author
        String author = getNonEmptyString("Enter Author: ", "Please enter a valid non-empty author");
        // Get genre
        String genre = getNonEmptyString("Enter Genre: ", "Please enter a valid non-empty genre");

        // Depending on type of book we get either the number of pages or the number of minutes for the book
        if (choice == 1) {
            int pages = getValidInt("Enter Number of Pages: ", 0);
            PrintedBook pb = new PrintedBook(title, author, genre, pages);
            System.out.println("Added: " + pb);
        } else {
            int minutes = getValidInt("Enter Duration (in minutes): ", 0);
            AudioBook ab = new AudioBook(title, author, genre, minutes);
            System.out.println("Added: " + ab);
        }
    }

    // Method to Display All Books (Calls default interface method)
    private static void handleDisplayAllBooks() {
        List<AbstractBook> books = AbstractBook.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("\nNo books stored yet.");
        } else {
            // Invoke default method defined on Book interface
            books.get(0).displayAllBooksDetails();
        }
    }

    private static void handleNumberBooksPerGenre(){
        List<AbstractBook> books = AbstractBook.getAllBooks();
        AbstractBook referenceBook = books.get(0);
        referenceBook.numberBooksPerGenre();
    }

    // Method to Search Books
    private static void handleSearchBooks() {
        boolean search = true;

        if (AbstractBook.getAllBooks().isEmpty()) {
            System.out.println("\nNo books available to sort.");
            return;
        }
        // User chooses what to search by
        System.out.println("\n--- SEARCH BOOKS ---");
        System.out.println("1. Search by Title (partial match)");
        System.out.println("2. Search by Author");
        System.out.println("3. Search by Genre");
        System.out.println("4. Search by Book Type (PrintedBook / AudioBook)");
        int userOption = getValidChoice("Choose search option:\n", 1, 4);

        // User search query
        String query;
        // List to store results. Will print later
        List<AbstractBook> results;

        // Switch for user search choice
        switch (userOption) {
            case 1:
                System.out.println("Enter search query:\n");
                query = scanner.nextLine().trim();
                results = AbstractBook.searchByTitle(query);
                break;
            case 2:
                System.out.println("Enter search query:\n");
                query = scanner.nextLine().trim();
                results = AbstractBook.searchByAuthor(query);
                break;
            case 3:
                System.out.println("Enter search query:\n");
                query = scanner.nextLine().trim();
                results = AbstractBook.searchByGenre(query);
                break;
            case 4:
                // Get user choise for printed or audio and call method accordingly
                int input = getValidChoice("Select Book Type (1 = PrintedBook, 2 = AudioBook): ", 1, 2);
                if (input == 1) results = AbstractBook.searchByType("PrintedBook");
                else results = AbstractBook.searchByType("AudioBook");
                break;
            default:
                results = new ArrayList<>();
                break;
        }
        // Return search results if something found
        System.out.println("\n--- SEARCH RESULTS (" + results.size() + " found) ---");
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            for(AbstractBook b: results){
                System.out.println(b);
            }}
    }

    // Method to call Sort Books methods
    private static void handleSortBooks() {
        if (AbstractBook.getAllBooks().isEmpty()) {
            System.out.println("\nNo books available to sort.");
            return;
        }

        // Get user to choose how to sort by
        System.out.println("\n--- SORT BOOKS ---");
        System.out.println("1. Sort by Title (A-Z)");
        System.out.println("2. Sort by Author (A-Z)");
        System.out.println("3. Sort by Computed Cost (Low to High)");
        System.out.println("4. Sort by Computed Cost (High to Low)");
        int userOption = getValidChoice("Choose sort option: \n",1,4);

        // ArrayList that will have sorted list
        List<AbstractBook> sortedList;
        switch (userOption) {
            case 1:
                sortedList = AbstractBook.getSortedByTitle();
                break;
            case 2:
                sortedList = AbstractBook.getSortedByAuthor();
                break;
            case 3:
                sortedList = AbstractBook.getSortedByCost(true);
                break;
            case 4:
                sortedList = AbstractBook.getSortedByCost(false);
                break;
            default:
                sortedList = new ArrayList<>();
                break;
        }

        System.out.println("\n--- SORTED BOOKS ---");
        sortedList.forEach(System.out::println);
    }

    // Method to Display Statistics & Last N Books
    private static void handleDisplayStatistics() {
        List<AbstractBook> books = AbstractBook.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("\nNo books stored yet. Statistics are unavailable.");
            return;
        }
        // Get a book from the list so we can use the AbstractBook methods
        AbstractBook referenceBook = books.get(0);

        System.out.println("\n================ SYSTEM STATISTICS ================");
        System.out.printf("Total Books Stored       : %d%n", books.size());
        System.out.printf("Total Computed Cost      : $%.2f%n", referenceBook.getTotalCost());
        System.out.printf("Average Printed Pages    : %.2f pages%n", PrintedBook.getAveragePages());
        System.out.printf("Average Audio Duration   : %.2f minutes%n", AudioBook.getAverageDuration());

        System.out.println("\n--- Books Per Genre ---");
        referenceBook.numberBooksPerGenre();
        System.out.println("===================================================");

        // Display statistics of last n books
        AbstractBook.displayLastSixOverallBooks();
        PrintedBook.displayLastThreePrintedBooks();
        AudioBook.displayLastThreeAudioBooks();
    }

    private static void handleDisplayPrintedStatistics(){
        List<AbstractBook> books = AbstractBook.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("\nNo books stored yet. Statistics are unavailable.");
            return;
        }

        System.out.println("\n================ SYSTEM STATISTICS ================");
        System.out.printf("Total Printed Books Stored       : %d%n", PrintedBook.printedCount);
        System.out.printf("Total Computed Cost      : $%.2f%n", PrintedBook.getTotalPrintedCost());
        System.out.printf("Average Printed Pages    : %.2f pages%n", PrintedBook.getAveragePages());
        System.out.println("===================================================");

        PrintedBook.displayLastThreePrintedBooks();
    }

    private static void handleDisplayAudioStatistics(){
        List<AbstractBook> books = AbstractBook.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("\nNo books stored yet. Statistics are unavailable.");
            return;
        }

        System.out.println("\n================ SYSTEM STATISTICS ================");
        System.out.printf("Total Audio Books Stored       : %d%n", AudioBook.audioCount);
        System.out.printf("Total Computed Cost      : $%.2f%n", AudioBook.getTotalAudioCost());
        System.out.printf("Average Duration Minutes    : %.2f minutes%n", AudioBook.getAverageDuration());
        System.out.println("===================================================");

        AudioBook.displayLastThreeAudioBooks();
    }
    // Method to Save to File
    private static void handleSaveToFile() {
        if (AbstractBook.getAllBooks().isEmpty()) {
            System.out.println("\nNo books stored yet. Nothing to save.");
            return;
        }
        System.out.print("\nEnter filename to save (e.g., books.txt): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = "books.txt";
        AbstractBook.saveBooksToFile(filename);
    }

    // Method to Load from File
    private static void handleLoadFromFile() {
        System.out.print("\nEnter filename to load (e.g., books.txt): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = "books.txt";
        AbstractBook.loadBooksFromFile(filename);
    }

    // Helper method to loop until the user enters one of the allowed menu choices
    private static int getValidChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input <= max && input >= min){
                    return input;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid int");
            }
            System.out.println("Not valid choice");
        }
    }

    // Helper method to loop until the user enters a non-empty string
    private static String getNonEmptyString(String prompt, String error) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println(error);
        }
    }

    // Helper method to loop until the user enters a valid integer >= min
    private static int getValidInt(String prompt, int min) {
        while (true) {
            System.out.println(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min) {
                    return value;
                }
                System.out.println("Please enter a number greater than or equal to " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("Not Valid Input");
            }
        }
    }
}