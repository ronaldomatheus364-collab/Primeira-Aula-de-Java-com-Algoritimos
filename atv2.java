/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dobromeio;
import java.util.Scanner;
/**
 *
 * @author Matheus-TI
 */
public class DobroMeio {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
     
         System.out.print("Digite um numero ");
        int n1 = leitor.nextInt();
	  System.out.print("Digite outro numero ");
        int n2 = leitor.nextInt();
		int totalmult = n1 * n2;
		System.out.println("Total da multiplicacao: " + totalmult );
                int div= n1 * n2 /2;
                System.out.println(" Metade da multiplicacao " + div);
                
}
}
    

