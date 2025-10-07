/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reto3_u2;

import java.util.Scanner;

/**
 *
 * @author Manuel Soto (Stll)
 */
public class Reto3_U2 {

 /**
     * Este programa calcula el factorial de un número.
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingresa el numero: ");
        int numero = leer.nextInt();

        int resultado = factorial(numero);
        System.out.println("El factorial de " + numero + " es " + resultado);
    }
    public static int factorial(int x){
        int resultado = 1;
        for (int i = 1; i <= x; i++){
            resultado *= i;  
        }
        return resultado;
    }
}
