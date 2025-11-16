public class Calculator{

private double number1;
private double number2;
public Calculator(double number1, double number2){
    this.number1 = number1;
    this.number2 = number2;
}
public double add(){
    return number1 + number2;
}
public double subtract(){
    return number1 - number2;
}
public double multiply(){
    return number1 * number2;
}
public double divide(){
    if(number2 != 0){
        return number1/number2;
        
    }else{
        System.out.println("Error:Division by zero is not allowed.");
        return 0;
    }

        
}
public static void main (String[] args){
    Calculator calc = new Calculator(10.0,0.0);
    System.out.println("Addition: " + calc.add());
    System.out.println("Subtraction: " + calc.subtract());
    System.out.println("Multiplication: " + calc.multiply());
    System.out.println("Division: " + calc.divide());
 }
}