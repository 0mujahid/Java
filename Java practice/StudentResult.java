import java.util.ArrayList;

public class StudentResult {
    private String name;
    private ArrayList<Integer> marks;
    private int total,avg;
    public StudentResult(String name, ArrayList<Integer> marks){
        this.name = name;
        this.marks = new ArrayList<>(marks);
    }
    public void calculateTotalAndAverage(){
        total = 0;
        for(int mark : marks){
            total += mark;
        }
        avg = total / marks.size();
        if(avg >=50){
            System.out.println(name+": Passed");
        }else{
            System.out.println(name+": Failed");
        }
    }

public void DisplayInfo(){
    System.out.println("Student Name: " + name);
   
        for(int i =1; i<=marks.size() ;i++){
        System.out.println("Student "+ i + " Marks: " + marks.get(i-1));
    }

    System.out.println("Total Marks: " + total);
    System.out.println("Average Marks: " + avg);
}
}

