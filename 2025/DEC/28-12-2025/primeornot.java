import java.util.*;
public class primeornot {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to check prime or not:");
        int n = sc.nextInt();
        int counter = 0;
        for(int i = 1;i<=n;i = i+1){
            if(n%i == 0){
            counter = counter+1;     
            }
        }
        if(counter == 2){
            System.out.println("The number is prime");
        }
        else{
            System.out.println("The number is not prime");
        }
    }
}
