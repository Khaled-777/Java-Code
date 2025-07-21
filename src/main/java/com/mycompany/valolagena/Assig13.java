
package com.mycompany.valolagena;

import java.util.Scanner;

class Find{
    public void Fibo(int x){
        int first = 0;
        int second = 1;
        int fibo = 0;
        for (int i = 3; i <=x; i++) {
            fibo = first + second;
            first = second;
            second = fibo;
        }
        System.out.println("You "+x+"th position number is "+ fibo+".");
    }
}
public class Assig13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Which position fibo you want : ");
        int n = input.nextInt();
        Find f = new Find();
        f.Fibo(n);
    }
    
}
