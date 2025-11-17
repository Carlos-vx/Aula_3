/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula3;

import java.util.Scanner;

        
/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Aula5 {

    public static void main(String[] args) {
        
        //Criar um Scanner para criar um input no JAVA
        Scanner scanner = new Scanner(System.in);
        String nome;
        
        //interagir com o usuario
        System.out.println ("Por favor, digite seu nome  :");
        
        //Entrada : lê o nome
        nome = scanner.nextLine();
        
        //Mostre oque foi digitado e atribuido
        System.out.println ("Seu nome é : " + nome);
        
       scanner.close();
      
    }
}
