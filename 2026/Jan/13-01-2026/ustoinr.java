import java.util.Scanner;

public class ustoinr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Ammount of USD:");
        Double usd = sc.nextDouble();
        Double exchangeRate = 90.0;
        Double inr;
        inr = usd * exchangeRate;
        System.out.println();
        System.out.println("Converted USD into INR:"+inr);
    }
}
