/**
 * P24 : A program that takes a number and then prints "Yes" if it's prime, "No" if it's not prime.
 * @author Tara Fani
 * @version 1.0
 * @since 12/14/2025
 */

import java.util.Scanner;

public class P24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n=input.nextInt();
        int count=0;
        for (int x=1;x<=n;x++){
            if (n%x==0){
                count++;
            }
        }
       // System.out.println(count);
        if(count==2){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }// end of mian
}// end of class
