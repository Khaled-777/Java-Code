
package com.mycompany.valolagena;

import java.util.Scanner;


public class Fahrenhrit_To_Celsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Fahrenheit Tempreture : ");
        double Fahn,c ;
        Fahn = input.nextDouble();
        c = (Fahn - 32 ) * 5/9; 
        System.out.println("Fahrenhrit to Conversion Celsius :" + c );
    }
    
    
}
