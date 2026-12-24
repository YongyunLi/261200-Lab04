//680610786 Yuenyong Rungrueang
public class HealthRecord {
    // Instance fields
    private int height;               // person's height in centimeters
    private boolean isCounted = false; // true once this record is included in the counter

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Class-level tracking (static)
    // Start at the opposite ends of the permitted range,
    // so the first valid height always replaces them
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    private static int counter = 0;       // count number of objects
    private static double averageHeight;  // track average height

    public HealthRecord(int height) {
        setHeight(height);  // uses the current counter (n) to update the average
        counter++;          // this object is now counted (n + 1)
        isCounted = true;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        int oldHeight = this.height;

        // Validate height is within the permitted range (30 to 275 cm)
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;

            // Update tallest and shortest heights only when a valid height is set
            if (this.height > tallestHeight) {
                tallestHeight = this.height;
            }
            if (this.height < shortestHeight) {
                shortestHeight = this.height;
            }
        } else {
            // Invalid height (negative, zero, too short or too tall) uses the default
            this.height = DEFAULT_HEIGHT;
        }

        // Update the average with the height actually stored (after validation)
        if (!isCounted) {
            if (counter == 0) {
                // First entry: the average is simply this height
                averageHeight = this.height;
            } else {
                // New entry: y' = (y * n + x) / (n + 1)
                averageHeight = (averageHeight * counter + this.height) / (counter + 1);
            }
        } else {
            // Existing record changed: replace its old height in the average
            averageHeight = (averageHeight * counter - oldHeight + this.height) / counter;
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    // Returns this person's details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns the tallest, shortest and average heights of all records
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
               "The shortest height (cm): " + getShortestHeight() + "\n" +
               String.format("The average height (cm): %.2f", getAverageHeight());
    }

    // Displays the class statistics
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}
