import java.util.Scanner;

public class simpleintrest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double price,rate,time;
        System.out.print("Enter Principle:");
        price = sc.nextDouble();
         System.out.print("Enter Rate :");
        rate= sc.nextDouble();
         System.out.print("Enter Time:");
        time = sc.nextDouble();
        double si = (price*rate*time)/100;
        System.out.println("Simple intrest :"+si);
    }
}