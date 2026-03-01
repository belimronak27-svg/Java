import java.util.Scanner;

class calculator {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        // float a = sc.nextInt();
        // float b = sc.nextInt();
        // System.out.println("The addition is "+(a+b));
        // System.out.println("The Subtraction is "+(a-b));
        // System.out.println("The Multiplaction is "+(a*b));
        // System.out.println("The Divition is "+(a/b));
        // System.out.println("The Riminder is "+(a%b));
        float a = sc.nextInt();
        float b = sc.nextInt();
        float sum = a+b;
        System.out.println("The addition is "+sum);
        float sum2 = a-b;
        System.out.println("The Subtraction is "+sum2);
        float sum3 = a*b;
        System.out.println("The Multiplaction is "+sum3);
        float sum4 = a/b;
        System.out.println("The Divition is "+sum4);
        float sum5 = a%b;
        System.out.println("The Riminder is "+sum5);
    }    
}
