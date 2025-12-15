/**
 * P40 : A program that prints the 50th prime number.
 * @author Tara Fani
 * @version 1.0
 * @since 12/14/2025
 */

import java.util.Scanner;

public class P40 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int primecount=0;
        int n=0;

        while (primecount<50){
            n++;

            int count=0;
            for(int x=1;x<=n;x++){
                if(n%x==0){
                    count++;
                }
            }
            if(count==2){
                primecount++;
            }
        }// end of while primecount
        System.out.println(n);

    }// end of main
}// end of class
