public class CoffeeMachine {

    public static void main(String[] args) {
        System.out.println("Starting coffee machine...");
        try {
            brew();
        } catch (RuntimeException e) {
            System.out.println("ERROR! " + e.getMessage());
        } finally {
            System.out.println("Machine shutting down...");
        }
    }

    public static void brew() {
        try {
            if (Math.random() > 0.5) {
                throw new ArithmeticException("Overheated!");
            }
            System.out.println("Done");
        } catch (ArithmeticException e) {
            System.out.println("WARNING! " + e.getMessage());
            throw new RuntimeException("System Failure!");
        } finally {
            System.out.println("Cleaning up");
        }
    }
}

