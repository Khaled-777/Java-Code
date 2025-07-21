
package com.mycompany.valolagena;

import java.util.Scanner;

public class TimeTebel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int m,n ;
        
        System.out.print("Enter frist number :");
        m = input.nextInt();
        
         System.out.print("Enter last number :");
        n = input.nextInt();
        for (int i = m; i <= n; i++) {
            for (int j = 1; j <=10; j++) {
            System.out.println(i+" x "+j+" = "+i*j ); 
            }
            System.out.println();
        }
         
        
        
        
    }
    
}
