
package com.mycompany.valolagena;

import java.util.Scanner;


public class Ass8{

    public static void main(String []args){
        Scanner input = new Scanner (System.in);
        System.out.print("Enter any Digit :");
        int Digit;
        Digit = input.nextInt();
        switch (Digit){
            case 1:
                System.out.print("Than language bangla");
                break;
            case 2:
                System.out.print("Than language english");
                break;
            case 3:
                System.out.print("Than language hindi");
                break;
            case 4:
                System.out.print("Than language arabic");
                break;
            case 5:
                System.out.print("Than language korean");
                break;
            case 6:
                System.out.print("Than language urdu");   
                break;
            default :
                System.out.print("Wrong");
        }
       
        
        
        
        
    }
    
}
