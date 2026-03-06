/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atv6;
import java.util.Scanner;

/**
 *
 * @author Matheus-TI
 */
public class Atv6 {
public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
        System.out.print("Qual a largura do terreno? ");
        int mt= leitor.nextInt();
        System.out.print("Qual a profundidade do terreno? ");
        int pr= leitor.nextInt();
        int tl = (pr * mt);
        System.out.println(" O tamanho do seu terreno e: " + tl );
    }
}