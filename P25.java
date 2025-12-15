/**
 * P25 : A program that takes a number and then calculates and prints its factorial.
 * @author Tara Fani
 * @version 1.0
 * @since 12/14/2025
 */

import java.util.Scanner;

public class P25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = input.nextInt();

        int p=1;
        for (int x=1;x<=n;x++){
            p=p*x;
        }
        System.out.println(n + "! = " + p);
    }// end of main
}// end of class
