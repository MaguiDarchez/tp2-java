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
public class ejercicio3 {
    public static void main(String[] args) {
        // CLASIFICACION DE EDAD
        Scanner input = new Scanner(System.in);
        int edad;
        
        System.out.println("Ingrese su edad: ");
        edad = Integer.parseInt(input.nextLine());
        
        if (edad < 0) {
            System.out.println("Tu edad no puede ser negativa");
        } else if (edad < 12){
            System.out.println("Eres un nino");
        } else if (edad <= 17) {
            System.out.println("Eres un adolescente");
        } else if (edad <= 59) {
            System.out.println("Eres un adulto");
        } else {
            System.out.println("Eres un adulto mayor");
        }
    }
}
