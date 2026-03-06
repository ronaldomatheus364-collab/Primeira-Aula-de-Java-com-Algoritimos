/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soma;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class Soma {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
     {
         System.out.print("Digite o primeiro numero ");
        int n1 = leitor.nextInt();
        System.out.print("Digite o segundo numero ");
        int n2 = leitor.nextInt();
        int totalsoma = n1 * n2;
        System.out.print("Total da soma: " + totalsoma);
    }
}
}
