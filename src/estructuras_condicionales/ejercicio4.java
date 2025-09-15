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
public class ejercicio4 {
    public static void main(String[] args) {
        // CALCULADORA DE DESCUENTO SEGUN CATEGORIA
        Scanner input = new Scanner(System.in);
        int precio;
        char categoria;
        double descuento;
        
        System.out.println("Ingrese el precio del producto: ");
        precio = Integer.parseInt(input.nextLine());
        
        System.out.println("Ingrese la categoria (A,B,C): ");
        categoria = input.nextLine().charAt(0);
        
        switch (categoria){
            case 'A':
                descuento = 0.10;
                break;
            case 'B':
                descuento = 0.15;
                break;
            case 'C':
                descuento = 0.20;
                break;
            default:
                descuento = 0.0;
                break;
        }
        
        double monto_descuento = precio * descuento;
        double precio_final = precio - monto_descuento;

        System.out.println("Precio original: $" + precio);
        System.out.println("Descuento aplicado: $" + monto_descuento);
        System.out.println("Precio final: $" + precio_final);
    }   
}
