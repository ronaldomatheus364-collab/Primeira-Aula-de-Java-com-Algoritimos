/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atv9;
import java.util.Scanner;
/**
 *
 * @author Matheus-TI
 */
public class Atv9 {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Qual valor da conta? ");
        double ct= leitor.nextDouble();
        System.out.println("Gorjeta \n: " + ct * 0.10 );
    }
}
