import java.util.Scanner;

public class loop {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    // for(int Start = 0;Start <= n;Start = Start + 1){
    //     System.out.println(Start);
    // }
    /*while loop */
    int i = 0;
    // while (i <=n){
    //     System.out.println(i);
    //     i = i+1;
    // }
    do{
        System.out.println(i);
        i = i+1;
    }while(i<=n);
   } 
}