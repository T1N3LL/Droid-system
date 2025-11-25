// This class contains the main method that runs the Droid program.
public class StartDroid {
    public static void main(String[] args) {

        // Creating the first droid named Codey
        Droid robot1 = new Droid("Codey");
        System.out.println(robot1.toString());

        // Creating the second droid named Mia
        Droid robot2 = new Droid("Mia");
        System.out.println(robot2.toString());

        // Displaying the starting battery levels
        System.out.println("\n--- Initial State ---");
        robot1.energyReport();
        robot2.energyReport();

        // Codey performs some tasks, lowering the battery each time
        System.out.println("\n--- Task Performance ---");
        robot1.performTask("running diagnostics");
        robot1.performTask("compiling code");
        robot1.performTask("cleaning the workshop");

        // Show battery levels after tasks
        System.out.println("\n--- After Tasks ---");
        robot1.energyReport();
        robot2.energyReport(); // Mia still has full battery

        // Swapping energy levels between the two droids
        robot1.energyTransfer(robot2);

        // Demonstrating final state
        System.out.println("--- Final Check ---");
        robot1.performTask("singing a happy tune"); // Codey has more battery now
        robot1.energyReport();
        robot2.energyReport();
    }
}
