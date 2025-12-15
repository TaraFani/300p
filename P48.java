/**
 * P48 : A program that takes a number and then prints the product of its digits.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */

import java.util.Scanner;

public class P48 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();
        int p=1;
         while (n>0){
             int x=n%10;
             p=p*x;
             n=n/10;
         }// end of while
        System.out.println("Product is: " + p);
    }// end of main
}// end of class
