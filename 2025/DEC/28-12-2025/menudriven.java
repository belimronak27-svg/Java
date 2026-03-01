import java.util.*;
public class menudriven {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int a ;
        int mark ;
        do{
            System.out.print("Science :");
            mark = sc.nextInt();
            if (mark >= 40){
            System.out.println("your are pass");
        }
        else {
            System.out.println("fail bro,dont matter");
        }
        System.out.println("Enter 1 to keep input otherwise 0 to end");
        a = sc.nextInt();
        }while(a!=0);
    }
}
