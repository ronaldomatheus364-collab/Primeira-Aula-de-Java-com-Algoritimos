/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atv10;
import java.util.Scanner;
/**
 *
 * @author Matheus-TI
 */
public class Atv10 {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
            System.out.println("Valor em R$(Reais) que sera convertido para dolar? ");
            double rs= leitor.nextDouble();
            System.out.println("O valor que voce recebera sera: " + rs * 5.24 );
    }
}
