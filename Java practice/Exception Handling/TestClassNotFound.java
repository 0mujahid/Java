public class TestClassNotFound {
    public static void main(String[] args) {
        try {
            Class.forName("NonExistentClass");
        }catch(ClassNotFoundException e){
            System.out.println("Class Not Found Exception Occurred");
        }finally{
            System.out.println("Execution Completed");
        }
    }
    
}
