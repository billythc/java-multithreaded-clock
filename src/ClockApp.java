import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * A Simple Clock Application demonstrating Java Multithreading and Thread Priorities.
 */
public class ClockApp {

    // Shared variable to hold the formatted time
    private static volatile String currentTime;

    public static void main(String[] args) {
        // 1. Create the Update Thread (Background Task)
        Thread updateThread = new Thread(() -> {
            while (true) {
                try {
                    // Fetch and format the current date and time
                    SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy");
                    currentTime = formatter.format(new Date());

                    // Small sleep to prevent CPU hogging
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.err.println("Update Thread Interrupted");
                }
            }
        });

        // 2. Create the Display Thread (Console Output Task)
        Thread displayThread = new Thread(() -> {
            String lastDisplayed = "";
            while (true) {
                // Only print if the time has actually changed
                if (currentTime != null && !currentTime.equals(lastDisplayed)) {
                    System.out.println("Current Time: " + currentTime);
                    lastDisplayed = currentTime;
                }
                try {
                    Thread.sleep(500); // Update display every half second
                } catch (InterruptedException e) {
                    System.err.println("Display Thread Interrupted");
                }
            }
        });

        // 3. Set Thread Priorities
        // The display thread is given higher priority as per requirements
        updateThread.setPriority(Thread.MIN_PRIORITY); // Priority 1
        displayThread.setPriority(Thread.MAX_PRIORITY); // Priority 10

        // 4. Start the Threads
        System.out.println("Starting Clock with Thread Priorities...");
        System.out.println("Display Thread Priority: " + displayThread.getPriority());
        System.out.println("Update Thread Priority: " + updateThread.getPriority());
        System.out.println("--------------------------------------------------");

        updateThread.start();
        displayThread.start();
    }
}