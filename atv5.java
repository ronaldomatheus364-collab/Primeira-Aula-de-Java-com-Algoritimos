/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conversordemetro;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class ConversorDeMetro {

    /**
     *
     * @param args
     */
        

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Qual a metragem");
        String cm = leitor.nextLine();
         System.out.print("Qual a Metragem? ");
         double met = leitor.nextDouble();
          double totaldemet = (100  * met);
    }
}
