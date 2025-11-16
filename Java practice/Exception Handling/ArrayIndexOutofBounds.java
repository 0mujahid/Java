public class ArrayIndexOutofBounds {
    public static void main(String[] args) {
        try{
            int[] array=new int[5];
            System.out.println(array[10]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index is Out of Bounds");
        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception Occurred");
        }catch(NullPointerException e){
            System.out.println("Null Pointer Exception Occurred");
        }
        finally{
            System.out.println("Execution Completed");
        }

    }
    
}
