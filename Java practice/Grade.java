
import java.util.Scanner;

public class Grade{

private double sub1;
private double sub2;
private double sub3;

public void UserInput(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Subject 1 Marks:");
    sub1 = sc.nextDouble();
    System.out.println("Enter Subject 2 Marks:");
    sub2 = sc.nextDouble();
    System.out.println("Enter Subject 3 Marks:");
    sub3 = sc.nextDouble();
    sc.close();
}
public double Avarage(){
    return (sub1 + sub2 + sub3 )/3;
}
public char determineGrade(){
    double avg = Avarage();
    if(avg>=80){
        return 'A';
    }else if(avg>=70){
        return 'B';
    }else if(avg>=60){
        return 'C';
    }else if(avg>=50){
        return 'D';
    }else{
        return 'F';
    }
}
public void Display(){
    double avg=Avarage();
    char grade = determineGrade();

    System.out.println("Subject 1 Marks:"+sub1);
    System.out.println("Subject 2 Marks:"+sub2);
    System.out.println("Subject 3 Marks:"+sub3);
    System.out.println("Avarage:"+avg);
    System.out.println("Grade:"+grade);

}
public static void main(String [] args){

Grade grade = new Grade();
grade.UserInput();
grade.Display();

}

}