/**
 * P82 : A program that takes a number and then prints its equivalent in base 2.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */

import java.util.Scanner;

public class P82 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n: ");
        long n = input.nextInt();

        long s=0;
        long p=1;
        while (n>0){
            s=s+p*(n%2);
            p=p*10;
            n=n/2;
        }// end of while
        System.out.println(s);

    }// end of main
}// end of class
