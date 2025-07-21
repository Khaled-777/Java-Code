
package com.mycompany.valolagena;

import java.util.Scanner;


public class PatternDemo1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter line number :");
        int n = input.nextInt();
        for (int row = n; row >= 0; row--) {
            for (int colm = 0; colm <=row; colm++) {
                System.out.print("  "+ colm );
                
            }
            System.out.println();
            
        }
    }
    
}
