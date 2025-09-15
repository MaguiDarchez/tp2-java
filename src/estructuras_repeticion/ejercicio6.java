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
public class ejercicio6 {
    public static void main(String[] args) {
        // CONTADOR DE POSITIVOS, NEGATIVOS Y CEROS
        Scanner input = new Scanner(System.in);
        int num = 0;
        int cont_pos = 0;
        int cont_neg = 0;
        int cont_cer = 0;
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            num = Integer.parseInt(input.nextLine());
            if (num > 0){
                cont_pos = cont_pos +1;
            } else if (num < 0){
                cont_neg = cont_neg +1;
            } else {
                cont_cer = cont_cer +1;
            }
        }
        
        System.out.println("Resultados: ");
        System.out.println("Positivos: " + cont_pos);
        System.out.println("Negativos: " + cont_neg);
        System.out.println("Ceros: " + cont_cer);
    }
}
