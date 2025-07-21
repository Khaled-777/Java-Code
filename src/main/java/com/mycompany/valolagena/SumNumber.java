
package com.mycompany.valolagena;
import java.util.Scanner;

public class SumNumber {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Ener The Frist Number M :");
        int m = sc.nextInt();
        
        System.out.print("Enter The Sceond Number N :");
        int n = sc.nextInt();
        
        int i , sum = 0;
        for (i=m;i<=n; i++){
            if (i % 2 != 0){
                sum = sum+= i;
                System.out.print(" " + i);
            }
            
           
        }
        System.out.println("");
        System.out.println("Sum Of Odd The Numbres From M to N : "+sum);
    }
    
}
