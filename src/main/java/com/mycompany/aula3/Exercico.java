/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula3;

import java.util.Scanner;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercico {

    public static void main(String[] args) {
        
        //Variaveis
        String nome;
        String animal;
        int idade;
        
        //Sistema
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite seu nome : ");
     
        nome = teclado.nextLine();
        
        System.out.println("Digite sua idade : ");
      
        idade = teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("Digite um animal : ");
      
        animal = teclado.nextLine();
        
        //Resultado
        System.out.println("Seu nome é " + nome);
        System.out.println("Sua idade é " + idade);
        System.out.println("O animal que você escolheu é : " + animal);
        
    }
        
        
}
