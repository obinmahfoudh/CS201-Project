// OOP Concept: Abstraction
// The Book interface defines the contracts that implementing classes must implement
// without exposing underlying implementation details.
public interface BookInterface {

    // Abstract method to print number of books per genre
    void numberBooksPerGenre();
    // Abstract method to get the total cost
    double getTotalCost();

    // Default method for displaying details of all stored books
    default void displayAllBooksDetails() {
        System.out.println("\n---------- ALL STORED BOOKS ----------");
        if (AbstractBook.getAllBooks().isEmpty()) {
            System.out.println("No books currently stored in the system.");
        } else {
            for(AbstractBook book: AbstractBook.getAllBooks()){
                System.out.print(book);
            }
        }
        System.out.println("\n--------------------");
    }
}