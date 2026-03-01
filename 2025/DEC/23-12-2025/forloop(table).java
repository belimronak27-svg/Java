import java.util.*;

 class forlooptable{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        // int n = sc.nextInt();
        // int sum = 0;
        // for(int i = 1 ; i <= n ; i = i + 1){
        //     sum = sum + i;
        // }
        // System.out.println(sum);

        //-------TABLE--------//
        int n = sc.nextInt();
        for(int i = 1 ; i < 11 ; i = i + 1){
            System.out.println(n + " * " + i + " = " + (n*i) );
        }
    }
}