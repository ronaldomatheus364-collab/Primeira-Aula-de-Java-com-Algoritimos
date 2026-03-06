/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atv8;
import java.util.Scanner;

/**
 *
 * @author Matheus-TI
 */

public class Atv8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
            System.out.println("Quanto voce ganha por hora?");
            double vhr= leitor.nextDouble();
            System.out.println("Quantas horas trabalhadas esse mes?");
            double hr= leitor.nextDouble();
            double sm= (vhr * hr);
            System.out.println("Esse e o valor que voce ira receber messe mes:" + sm);
    }
}
