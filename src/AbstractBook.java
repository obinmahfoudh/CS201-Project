import java.io.*;
import java.util.*;

/**
 * OOP Concept: Abstraction & Inheritance:
 * AbstractBook implements the Book interface and serves as the base class (superclass)
 * for PrintedBook and AudioBook. It is abstract so cannot be instantiated directly.
 */
public abstract class AbstractBook implements BookInterface {

    // Shared static collection for application
    // Make it static so it stays the same throughout application
    // OOP Polymorphism. Stores both PrintedBook and AudioBook objects in an arraylist of AbstractBooks
    // This works because the PrintedBook and AudioBook are subclasses or AbstractBook and so can be an instance of both classes
    public static List<AbstractBook> allBooks = new ArrayList<>();
    public static LinkedList<AbstractBook> lastSixBooks = new LinkedList<>();

    public static List<String> genres = new ArrayList<>();

    /**
     * OOP Concept: Encapsulation:
     * Fields are marked private to restrict direct external modification.
     * They're only accessible through the constructors and the public getter and setter methods.
     */
    private String title;
    private String author;
    private String genre;
    private double cost;
    private String bookType;

    // Constructor for generic abstract book. Using stuff shared between printed and audiobook like title, author, genre, cost, and bookType
    public AbstractBook(String title, String author, String genre, double cost, String bookType) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.cost = cost;
        this.bookType = bookType;

        // When book is made we add it to global list
        allBooks.add(this);

        // Keeps track of last 6 books added
        lastSixBooks.addLast(this);
        // If there are more than 6 books we remove the first one
        if (lastSixBooks.size() > 6) {
            lastSixBooks.removeFirst();
        }
        // Add genre to the genres list if it doesnt exist there already
        addGenre(this.genre);
    }

    // Constructor for generic abstract book. Using stuff shared between printed and audiobook like title, author, genre, cost, and bookType
    public AbstractBook(String title, String author, String genre, String bookType) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.bookType = bookType;

        // When book is made we add it to global list
        allBooks.add(this);

        // Keeps track of last 6 books added
        lastSixBooks.addLast(this);
        // If there are more than 6 books we remove the first one
        if (lastSixBooks.size() > 6) {
            lastSixBooks.removeFirst();
        }
        // Add genre to the genres list if it doesnt exist there already
        addGenre(this.genre);
    }

    // Getters
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
    }
    public double getCurrentCost(){
        return cost;
    }
    public String getBookType() {
        return bookType;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setCost(double cost) {
        this.cost = cost;
    }
    public void setBookType(String bookType) {
        this.bookType = bookType;
    }

    // OOP Concept: Abstraction. Method defines a contract that the inherited subclasses need to implement.
    // Abstract method to get cost depending on type that printedbook and audiobook needs to implement.
    public abstract double getCost();

    // Method to return all books stored in the allBooks arraylist
    // How we access the stored books
    public static List<AbstractBook> getAllBooks() {
        return allBooks;
    }

    // Method to add genre to genre list from constructor
    // If genre is not seen before then we add it to the genreList
    public void addGenre(String inputGenre){
        inputGenre = inputGenre.strip().toLowerCase();
        boolean newGenre = true;
        for(String genre: genres){
            if (inputGenre.equalsIgnoreCase(genre)) {
                newGenre = false;
                break;
            }
        }
        if (newGenre){
            genres.add(inputGenre);
        }
    }

    // OOP Concept: Polymorphism:
    // This method iterates over all Books and calls b.getCost(). The program automatically sends the call to either PrintedBook.getCost() or AudioBook.getCost() depending on what type it is.
    @Override
    public double getTotalCost() {
        double total = 0.0;
        for (AbstractBook b : allBooks) {
            total += b.getCost();
        }
        return total;
    }

    // This method counts all books per genre
    // Loops through all genres we stored then through all books and counts the number of books in that genre
    @Override
    public void numberBooksPerGenre() {
        for (String genre: genres) {
            int count = 0;
            for(AbstractBook b: allBooks){
                if(b.getGenre().equalsIgnoreCase(genre)){
                    count += 1;
                }
            }
            System.out.printf("%s: %d%n", genre, count);
        }
    }

    // This method displays the last 6 overall books
    public static void displayLastSixOverallBooks() {
        System.out.println("\n=== LAST 6 OVERALL BOOKS ADDED ===");
        if (lastSixBooks.isEmpty()) {
            System.out.println("No books added yet.");
        } else {
            lastSixBooks.forEach(System.out::println);
        }
        System.out.println("==================================\n");
    }

    // Search Methods

    // Searches by title using contains to get partial matches
    public static List<AbstractBook> searchByTitle(String titleQuery) {
        List<AbstractBook> results = new ArrayList<>();
        for (AbstractBook b : allBooks) {
            if (b.getTitle().toLowerCase().contains(titleQuery.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }
    // Searches by author
    public static List<AbstractBook> searchByAuthor(String authorQuery) {
        List<AbstractBook> results = new ArrayList<>();
        for (AbstractBook b : allBooks) {
            if (b.getAuthor().equalsIgnoreCase(authorQuery.trim())) {
                results.add(b);
            }
        }
        return results;
    }
    // Searches by genre
    public static List<AbstractBook> searchByGenre(String genreQuery) {
        List<AbstractBook> results = new ArrayList<>();
        for (AbstractBook b : allBooks) {
            if (b.getGenre().equalsIgnoreCase(genreQuery.trim())) {
                results.add(b);
            }
        }
        return results;
    }
    // Searches by type
    public static List<AbstractBook> searchByType(String typeQuery) {
        List<AbstractBook> results = new ArrayList<>();
        for (AbstractBook b : allBooks) {
            if (b.getBookType().equalsIgnoreCase(typeQuery.trim())) {
                results.add(b);
            }
        }
        return results;
    }

    // Sorting functions
    // Sorts by title
    public static List<AbstractBook> getSortedByTitle() {
        List<AbstractBook> sorted = new ArrayList<>(allBooks);
        sorted.sort(Comparator.comparing(AbstractBook::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }
    // Sorts by author
    public static List<AbstractBook> getSortedByAuthor() {
        List<AbstractBook> sorted = new ArrayList<>(allBooks);
        sorted.sort(Comparator.comparing(AbstractBook::getAuthor, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }
    // Sorts by cost increasing oro decreasing depending on user choice
    public static List<AbstractBook> getSortedByCost(boolean increasing) {

        List<AbstractBook> sorted = new ArrayList<>(allBooks);
        if (increasing)
            sorted.sort(Comparator.comparingDouble(AbstractBook::getCurrentCost));
        else
            sorted.sort(Comparator.comparingDouble(AbstractBook::getCurrentCost).reversed());
        return sorted;
    }

    // Methods for saving and loading
    // Saves books to file
    public static void saveBooksToFile(String filename) {
        // Adds column label line then adds books. Based on example given on canvas.
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.printf("Title,Author,Genre,BookType,Pages,Duration_Minutes,Cost\n");
            for (AbstractBook b : allBooks) {
                if (b instanceof PrintedBook pb) {
                    writer.printf("%s,%s,%s,%s,%d,%s,%.2f%n",
                            pb.getTitle(), pb.getAuthor(), pb.getGenre(), "Printed", pb.getNumberOfPages(),
                            "null", pb.getCost());
                } else if (b instanceof AudioBook ab) {
                    writer.printf("%s,%s,%s,%s,%s,%d,%.2f%n",
                            ab.getTitle(), ab.getAuthor(), ab.getGenre(), "Audio", "null", ab.getDurationInMinutes(),
                            ab.getCost());
                }
            }
            System.out.println("Successfully saved " + allBooks.size() + " books to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Loads books from file
    public static void loadBooksFromFile(String filename) {
        int loadedCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            // Go past column label line
            line = reader.readLine();
            //System.out.println(line);
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 6) continue;

                String title = parts[0].trim();
                String author = parts[1].trim();
                String genre = parts[2].trim();
                String type = parts[3].trim();
                int pages = getInt(parts[4].trim());
                int duration = getInt(parts[5].trim());
                double baseCost = Double.parseDouble(parts[6].trim());

                if (type.equalsIgnoreCase("PrintedBook") || type.equalsIgnoreCase("PRINTED")) {
                    new PrintedBook(title, author, genre, baseCost, pages);
                    loadedCount++;
                } else if (type.equalsIgnoreCase("AudioBook") || type.equalsIgnoreCase("AUDIO")) {
                    new AudioBook(title, author, genre, baseCost, duration);
                    loadedCount++;
                }
            }
            System.out.println("Successfully loaded " + loadedCount + " books from " + filename);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
    // Helper to get int from field when it might be null
    public static int getInt(String value){
        if (value.trim().equalsIgnoreCase("null")) {
            return 0;
        }
        return Integer.parseInt(value.trim());
    }

    @Override
    public String toString() {
        return String.format("%n[%s] Title: \"%s\"%nAuthor: %s%nGenre: %s%nComputed Cost: $%.2f",
                bookType, title, author, genre, getCost());
    }
}