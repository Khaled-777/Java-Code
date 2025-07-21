
package com.mycompany.valolagena;
import java.util.Scanner;
public class NewClass {
    public static void main(String[] args) {
   Scanner sc = new Scanner (System.in);
        System.out.println("Enter the frist Number");
        int m = sc.nextInt();
        System.out.println("Enter The Second Number");
        int n = sc.nextInt();
        int i, sum = 0;
        for (i = m ;i<=n ; i++){
            if (i % 2 == 0){
                sum = sum += i;
                
            }
            
        }System.out.println("Sum a ever number "+ m+" to "+n+ " = " + sum );
    }
}