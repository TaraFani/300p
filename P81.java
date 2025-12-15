/**
 * P81 : A program that takes a number and then removes its zeros.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */

import java.util.Scanner;

public class P81 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = input.nextInt();
        int s=0;
        int p=1;
        while (n>0){
            if (n%10 !=0) {
                s = s + p*(n % 10);
                p=p*10;
            }
            n=n/10;
        }// end of while
        System.out.println(s);

    }// end of main
}// end of class
