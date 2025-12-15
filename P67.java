/**
 * P67 : A program that takes 100 numbers and then prints the number of numbers that are equal to their reciprocals.
 * @author Tara Fani
 * @version 1.0
 * @since 2025/12/14
 */

import java.util.Scanner;

public class P67 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n=0;
        double sumAvg=0.0d;
        int count=0;
        for(int x=1;x<=100;x++){
            System.out.println("Enter n (n>0):");
            n=input.nextInt();
            int n1=n;
            int p=0;

            while (n>0){
                int r=n%10;
                p=p*10+r;
                n=n/10;
            }// end of while
            if(p==n1){
                count++;
            }
        }// end of for x
        System.out.println("Count is: "+count);

    }// end of main
}// end of class
