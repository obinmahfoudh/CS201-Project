import java.util.LinkedList;

/**
 * OOP Concept - Inheritence:
 * AudioBook extends AbstractBook, inheriting its fields (title, author, genre)
 * and behaviors while adding audiobook specific fields and logic.
 */
public class AudioBook extends AbstractBook {
    // List to store last three AudioBooks
    public static LinkedList<AudioBook> lastThreeAudio = new LinkedList<>();
    public static int audioCount= 0;

    /**
     * Encapsulation:
     * Fields are marked private to restrict direct external modification.
     * They're only accessible through the constructors and the public getter and setter methods.
     */
    // Encapsulated field specific to AudioBook
    private int durationInMinutes;
    // Half of $0.50 per page = $0.25 per minute
    private static final double MINUTE_COST_RATE = 0.25;


    // This constructor is used when we have cost like when we load from file
    public AudioBook(String title, String author, String genre, double cost, int durationInMinutes) {
        super(title, author, genre, cost, "AudioBook");
        this.durationInMinutes = durationInMinutes;
        // Store the last 3 audiobooks added using the lastThreePrinted from AbstractBook
        lastThreeAudio.addLast(this);
        // If there are more than 3 books then remove the first one
        if (lastThreeAudio.size() > 3) {
            lastThreeAudio.removeFirst();
        }
        // Add to total count of audiobooks
        audioCount += 1;
    }

    // This constructor is used when adding new AudioBook and it calculates the cost itself
    public AudioBook(String title, String author, String genre, int durationInMinutes) {
        // Calls superclass constructor with booktype as AudioBook
        super(title, author, genre, "AudioBook");
        // Add Audiobook specific field
        this.durationInMinutes = durationInMinutes;

        // Calculate cost of book and add it to class fields
        setCost(getCost());

        // Store the last 3 audiobooks added using the lastThreePrinted from AbstractBook
        lastThreeAudio.addLast(this);
        // If there are more than 3 books then remove the first one
        if (lastThreeAudio.size() > 3) {
            lastThreeAudio.removeFirst();
        }
        // Add to total count of audiobooks
        audioCount += 1;
    }

    // Getters and setters for AudioBook specific fields
    // The other fields getters and setters are inherited from AbstractBook
    public int getDurationInMinutes() {
        return durationInMinutes;
    }
    public void setDurationInMinutes(int durationInMinutes){
        this.durationInMinutes = durationInMinutes;
    }

    /**
     * OOP Concept: Polymorphism (Method Overriding):
     * Overrides the getCost method to provide an AudioBook-specific cost calculation ($0.25 per minute).
     * When calling getCost the program will decide which getCost() method to call based on the type of the object so depending on if its an audiobook or a printed book
     */
    @Override
    public double getCost() {
        return durationInMinutes * MINUTE_COST_RATE;
    }
    // Returns the total cost of all audiobooks
    public static double getTotalAudioCost(){
        double cost= 0;
        for(AbstractBook b: allBooks){
            if(b instanceof AudioBook){
                cost += b.getCost();
            }
        }
        return cost;
    }

    // Method to compute average duration of all audiobooks
    public static double getAverageDuration() {
        int totalDuration = 0;
        int count = 0;
        // Go through all books and if its an audiobook add to our count and get the duration
        for (AbstractBook b : allBooks) {
            if (b instanceof AudioBook ab) {
                totalDuration += ab.getDurationInMinutes();
                count++;
            }
        }
        // If there are no audiobooks return 0 otherwise calculate the average
        if (count == 0) {
            return 0.0;
        } else {
            return (double) totalDuration / count;
        }
    }

    // Method to display full details of last 3 audiobooks
    public static void displayLastThreeAudioBooks() {
        System.out.println("\n=== LAST 3 AUDIOBOOKS ADDED ===");
        if (lastThreeAudio.isEmpty()) {
            System.out.println("No audiobooks added yet.");
        } else {
            lastThreeAudio.forEach(System.out::println);
        }
        System.out.println("================================\n");
    }

    // toString method to print audiobook details. Uses the AbstractBook toString to print the general book fields then adds the Audiobook specific field durantionInMinutes
    @Override
    public String toString() {
        return super.toString() + String.format("%nDuration: %d mins%n", durationInMinutes);
    }
}