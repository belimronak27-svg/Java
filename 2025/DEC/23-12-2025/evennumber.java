import java.util.*;
public class evennumber {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);    
        int n = sc.nextInt();
        for(int i = 0; i <= n; i = i +1){
            // System.out.println();
            if(n%2==0){
                System.out.println(i+"even number");
            }
            // else {
            //     System.out.println(i+"invalid number");
            // }
    }
}
}
// import java.util.Scanner;

// class EvenTillN {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n: ");
//         int n = sc.nextInt();

//         for (int i = 2; i <= n; i += 2) {
//             System.out.println(i);
//         }

//         sc.close();
//     }
// }