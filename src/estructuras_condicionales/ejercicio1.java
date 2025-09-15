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
public class ejercicio1 {
    public static void main(String[] args) {
        // VERIFICACION DE AÑO BISIESTO
        Scanner input = new Scanner(System.in);
        int anio;
        
        System.out.println("Ingrese un anio: ");
        anio = Integer.parseInt(input.nextLine());
        
        if (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) {
            System.out.println("El anio es bisiesto.");
        } else {
            System.out.println("El anio NO es bisiesto.");
        }
    }
}
