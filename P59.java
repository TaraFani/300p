/**
 * P59 : A program that takes a number and divides it into prime factors.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */

import java.util.Scanner;

public class P59 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.println("Enter n: ");
        int n=input.nextInt();
        int k=2;
        while (n>1){

            int count=0;
            while (n%k==0){

                n=n/k;
                count++;
            }
            if (count!=0){
                System.out.println(k +"^"+ count);
            }
            k++;
        }// end of while

    }// end of main
}// end of class
