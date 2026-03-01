import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Frist Number:");
        int a = sc.nextInt();
        System.out.print("Enter Second Number:");
        int b = sc.nextInt();
        System.out.print("Enter Third Number:");
        int c = sc.nextInt();
        if (a>=b && a>=c){
            System.out.println("Maximum number is Frist:"+a);
        }
        else if (b>=a && b>=c){
            System.out.println("Maximum number is Second:"+b);
        }
        else{
            System.out.println("Maximum number is Third:"+c);
        }
    }
}