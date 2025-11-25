// The Droid class represents a simple robot that can perform tasks
// and manage its battery level.
public class Droid {

    // Instance variables
    String name;
    int batteryLevel;

    // Constructor
    public Droid(String droidName) {
        name = droidName;
        batteryLevel = 100; // new droids start fully charged
    }

    // Getter method to access the droid's name
    public String getName() {
        return name;
    }

    // Describes the droid when printed
    public String toString() {
        return "Hello, I'm the droid: " + getName();
    }

    // Makes the droid perform a task, reducing battery by 10%
    public void performTask(String task) {
        if (batteryLevel >= 10) {
            System.out.println(getName() + " is performing task: " + task);
            batteryLevel -= 10; // task uses energy
        } else {
            // Not enough battery to perform the task
            System.out.println(getName() + " is too tired and cannot perform " + task + ". Battery critical!");
        }
    }

    // Prints the current battery level of the droid
    public void energyReport() {
        System.out.println(getName() + "'s current battery level is: " + batteryLevel + "%");
    }

    // Swaps battery levels between this droid and another droid
    public void energyTransfer(Droid partner) {
        System.out.println("\n--- Initiating energy transfer ---");
        System.out.println(this.getName() + " (" + this.batteryLevel + "%) is exchanging energy with "
                + partner.getName() + " (" + partner.batteryLevel + "%).");

        // Store this droid's battery level temporarily
        int temp = this.batteryLevel;

        // This droid takes the partner's battery level
        this.batteryLevel = partner.batteryLevel;

        // Partner droid receives the stored level
        partner.batteryLevel = temp;

        System.out.println("Transfer complete!");

        // Show updated battery levels
        this.energyReport();
        partner.energyReport();
        System.out.println("----------------------------------\n");
    }
}
