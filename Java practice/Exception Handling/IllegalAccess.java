public class IllegalAccess {
    public static void main(String[] args) throws InstantiationException, ClassNotFoundException {
        try {
            Class.forName("DBConnection1").newInstance();
        } catch (IllegalAccessException e) {
            System.out.println("Illegal Access Exception Occurred");
        } finally {
            System.out.println("Execution Completed");
        }
    }
    
}
