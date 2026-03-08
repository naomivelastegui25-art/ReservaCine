/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reservacine;

/**
 *
 * @author leoda
 */
import java.util.Scanner;

public class ReservaCine {
    public static void main(String[] args) {
       
        int[][] asientos = new int[3][4];
        Scanner leer = new Scanner(System.in);

        System.out.println("--- Sistema de Reserva de Cine ---");

       
        System.out.print("Ingrese fila (0 a 2): ");
        int f = leer.nextInt();
        System.out.print("Ingrese columna (0 a 3): ");
        int c = leer.nextInt();

     
        if (f >= 0 && f <= 2 && c >= 0 && c <= 3) {
       
            asientos[f][c] = 1;
            System.out.println("\n¡Asiento reservado con éxito!");
        } else {
            System.out.println("\nError: Fila o columna fuera de rango.");
        }


        System.out.println("\nEstado de la sala:");
        System.out.println("Col:  0  1  2  3");
        System.out.println("    ------------");

        for (int i = 0; i < 3; i++) { 
            System.out.print("F" + i + " | "); 
            for (int j = 0; j < 4; j++) { 
                System.out.print(asientos[i][j] + "  "); // Imprime el valor sin salto de línea
            }
            System.out.println(); 
        }

        leer.close(); 
    }
}2