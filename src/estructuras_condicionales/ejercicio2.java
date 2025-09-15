/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras_condicionales;

import java.util.Scanner;

/**
 *
 * @author Magui
 */
public class ejercicio2 {
    public static void main(String[] args) {
        // DETERMINAR EL MAYOR DE TRES NUMEROS
        Scanner input = new Scanner(System.in);
        int num1, num2, num3;
        
        System.out.println("Ingrese un numero entero: ");
        num1 = Integer.parseInt(input.nextLine());
        
        System.out.println("Ingrese otro numero entero: ");
        num2 = Integer.parseInt(input.nextLine());
        
        System.out.println("Ingrese otro numero entero: ");
        num3 = Integer.parseInt(input.nextLine());
        
        if (num1 > num2 && num1 > num3){
            System.out.println("El mayor es: " + num1);
        } else if (num2 > num1 && num2 > num3){
            System.out.println("El mayor es: " + num2);
        } else {
            System.out.println("El mayor es: " + num3);
        }
    }
}
