public class Exception {
    public static void main(String [] args){
        String num="10";
        try{
            int num1=Integer.parseInt(num);
            int num2=0;
            int division=num1/num2;
            System.out.println("Result: " + division);

        }catch(ArithmeticException e){
            System.out.println("Not divided by Zero");

        }catch(NumberFormatException e){
            System.out.println("Invalid Number Format");
    }finally{
            System.out.println("Execution Completed");
        }
    }

   
}
