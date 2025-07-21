
package com.mycompany.valolagena;

import java.util.Scanner;

public class Asif {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n, ruselt= 1;
        System.out.print("Enter The Last Number =");
        n = input.nextDouble();
        for ( double i = 1.5; i <= n; i= i+1) {
            System.out.print(i+"x"+i+ " ");
            ruselt = ruselt*i*i;
            
            
        }
        System.out.println();
        System.out.println(ruselt);
        
        
    }
    
}
