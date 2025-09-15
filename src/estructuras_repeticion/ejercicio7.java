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
public class ejercicio7 {
    public static void main(String[] args) {
        // VALIDACION DE NOTA ENTRE CERO Y DIEZ
        Scanner input = new Scanner(System.in);
        int nota;
                
        
        do {
            System.out.print("Ingrese su nota (0-10): ");
            nota = Integer.parseInt(input.nextLine());     
            
            if (nota < 0 || nota > 10){
                System.out.println("Error: Nota invalida. Ingrese una nota entre 0 y 10.");
            }
            
        } while (nota < 0 || nota > 10);
        
        System.out.println("Nota guardada correctamente.");
    }
}
