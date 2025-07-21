
package com.mycompany.valolagena;

import java.util.Scanner;


public class SumOfDigit {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in); 
        System.out.print("Enter any positive Digit :");
        int num = input.nextInt();
        int r,temp,sum =0;
        temp = num;
        
        while (temp!=0){
            r = temp%10;
            sum = sum+r;
            temp = temp/10;
            
                    
        }
       System.out.println("Sum Of Digit :"+sum); 
    }
    
}
