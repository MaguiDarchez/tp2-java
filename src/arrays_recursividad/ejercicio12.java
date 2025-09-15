/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays_recursividad;

/**
 *
 * @author Magui
 */
public class ejercicio12 {
    public static void main(String[] args) {
        //a. Declarar e inicializar array con precios.
        double [] precios = {199.99, 299.5, 149.75, 399, 89.99};
        
        //b. Mostrar valores originales de precios.
        System.out.println("Precios originales: ");
        
        for (int i = 0; i < precios.length; i++) {
            double precio = precios[i];
            System.out.println("Precio: $" + precio);
        }
        
        //c. Modificar el precio de un producto específico.
        precios[2] = 129.99;
        
        //d. Mostrar los valores modificados.
        System.out.println("Precios modificados: ");
        
        for (int i = 0; i < precios.length; i++) {
            double precio = precios[i];
            System.out.println("Precio: $" + precio);
        }
    }
}
