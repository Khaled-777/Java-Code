
package com.mycompany.valolagena;

import java.util.Scanner;


public class ReverseDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Any Number :");
        int num = input.nextInt();
        int r,temp,sum = 0;
        temp = num ;
        
        while (temp != 0){
            r = temp %10;
            sum = sum *10 +r ;
            temp = temp /10;
        }
        System.out.println(" Reverse of Number : "+sum);
    }
}
