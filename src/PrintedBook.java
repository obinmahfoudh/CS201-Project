import java.util.LinkedList;

/**
 * OOP Concept - Inheritence:
 * PrintedBook extends AbstractBook, inheriting its fields (title, author, genre)
 * and behaviors while adding printedbook specific fields and logic.
 */
public class PrintedBook extends AbstractBook {
    // List to store last three PrintedBooks
    public static LinkedList<PrintedBook> lastThreePrinted = new LinkedList<>();
    public static int printedCount= 0;

    /**
     * Encapsulation:
     * Fields are marked private to restrict direct external modification.
     * They're only accessible through the constructors and the public getter and setter methods.
     */
    // Encapsulated field specific to PrintedBook
    private int numberOfPages;
    // Cost per page. Final since it doesn't change
    private static final double PAGE_COST_RATE = 0.50;



    // This constructor is used when we have cost like when we load from file
    public PrintedBook(String title, String author, String genre, double cost, int numberOfPages) {
        // Calls superclass constructor with booktype as PrintedBook
        super(title, author, genre, cost, "PrintedBook");
        // Adds number of pages. Use max in case user gives a negative numbner or something
        this.numberOfPages = Math.max(0, numberOfPages);

        // Store the last 3 printed books added using the lastThreePrinted from AbstractBook
        lastThreePrinted.addLast(this);
        // If there are more than 3 books then remove the first one
        if (lastThreePrinted.size() > 3) {
            lastThreePrinted.removeFirst();
        }
        printedCount += 1;
    }

    // This constructor is used when adding new AudioBook and it calculates the cost itself
    public PrintedBook(String title, String author, String genre, int numberOfPages) {
        // Calls superclass constructor with booktype as PrintedBook
        super(title, author, genre, "PrintedBook");
        // Add printed book specific field
        this.numberOfPages = numberOfPages;

        // Calculate cost of book and add it to class fields
        setCost(getCost());

        // Store the last 3 printed books added using the lastThreePrinted from AbstractBook
        lastThreePrinted.addLast(this);
        // If there are more than 3 books then remove the first one
        if (lastThreePrinted.size() > 3) {
            lastThreePrinted.removeFirst();
        }
        printedCount += 1;
    }

    // Getters and setters for PrintedBook specific fields
    // The other fields getters and setters are inherited from AbstractBook
    public int getNumberOfPages() {
        return numberOfPages;
    }
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * OOP Concept: Polymorphism (Method Overriding):
     * Provides PrintedBook specific cost calculation ($0.50 per page).
     * When calling getCost the program will decide which getCost() method to call based on the type of the object so depending on if its an audiobook or a printed book
     */
    @Override
    public double getCost() {
        return numberOfPages * PAGE_COST_RATE;
    }

    // Returns the total cost of all PrintedBooks
    public static double getTotalPrintedCost(){
        double cost= 0;
        for(AbstractBook b: allBooks){
            if(b instanceof PrintedBook){
                cost += b.getCost();
            }
        }
        return cost;
    }

    // Method to compute average pages for all printed books
    public static double getAveragePages() {
        int totalPages = 0;
        int count = 0;
        // Go through all books
        // Polymorphism: Since PrintedBook is of type AbstractBook we can loop through all books and get instances of PrintedBook from it
        for (AbstractBook b : allBooks) {
            // If the book is a PrintedBook then add it to our counts
            // Can also use b.getBookType but then have to use string comparison so this is easier
            if (b instanceof PrintedBook pb) {
                totalPages += pb.getNumberOfPages();
                count++;
            }
        }
        // If there are no books just return 0 otherwise calculate the average and return it
        if (count == 0) {
            return 0.0;
        } else {
            return (double) totalPages / count;
        }
    }

    // Method to display full details of last 3 printed books
    public static void displayLastThreePrintedBooks() {
        System.out.println("\n=== LAST 3 PRINTED BOOKS ADDED ===");
        if (lastThreePrinted.isEmpty()) {
            System.out.println("No printed books added yet.");
        } else {
            lastThreePrinted.forEach(System.out::println);
        }
        System.out.println("==================================\n");
    }

    @Override
    // toString method to print printed book details. Uses the AbstractBook toString to print the general book fields then adds the PrintedBook specific field numberOfPages
    public String toString() {
        return super.toString() + String.format("%nPages: %d%n", numberOfPages);
    }
    }