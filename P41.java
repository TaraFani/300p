/**
 * P41 : A program that prints the first 50 terms of the Fibonacci sequence.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */
public class P41 {
    public static void main(String[] args) {
        long a=1;
        long b=1;
        System.out.println(a);
        System.out.println(b);
        long c=0;
        int count=2;

        while(count<=50){
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;
            count++;

        }
    }// end of main
}// end of class
