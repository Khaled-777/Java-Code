
package com.mycompany.valolagena;

import java.util.Scanner;


public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum,num,temp,r;
        System.out.print("Enter the Number :");
        sum = 0 ;
        num = input.nextInt();
        temp = num ;
        while (temp != 0){
            r = temp % 10;
            sum = sum + r*r*r;
            temp = temp/10;
        } 
        if(num == sum ){
            System.out.println(" This is Armstrong Number .");
        }
        else{
            System.out.println(" This is not Armstrong Number .");
        }
        
    }
    
}
