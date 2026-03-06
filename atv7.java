2/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.terceiroprojeto;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class TerceiroProjeto {

    /**
     *
     * @param args
     */
    
        
          public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
    int dias = 365;
      System.out.print("Digite a quantidade de anos: ");
    int ano = leitor.nextInt();
     System.out.println("Dias de vida com base no seus anos: " + dias  * ano);
    }
}
