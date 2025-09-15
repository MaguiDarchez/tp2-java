/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras_repeticion;

import java.util.Scanner;

/**
 *
 * @author Magui
 */
public class ejercicio5 {
    public static void main(String[] args) {
        // SUMA DE NUMEROS PARES
        Scanner input = new Scanner(System.in);
        int cont = -1;
        int acum = 0;
        
        while (cont != 0){
            System.out.print("Ingrese un numero (0 para terminar): ");
            cont = Integer.parseInt(input.nextLine());
            if (cont % 2 == 0 && cont != 0){
                acum += cont;
            }                       
        }
        
        System.out.println("La suma de los numeros pares es: " + acum);
    }
}
