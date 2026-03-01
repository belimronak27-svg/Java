import java.util.*;
class studentmark {
    public static void main(String[] args){
        System.out.println("Match Score");
        Scanner sc = new Scanner (System.in);
        int mark = sc.nextInt();
        if(mark>=90){
            System.out.println("This is good");
        }
        else if(mark>=80 || mark>=60){
            System.out.println("This is also good");
        }
        else if(mark<=59 || mark>=0){
            System.out.println("this is also good");
            System.out.println("marks don't matter but our afforts does");
        }
    }    
}