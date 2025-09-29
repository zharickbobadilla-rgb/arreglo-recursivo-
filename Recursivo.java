/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ZHARICK
 */
import java.util.Scanner;

public class Recursivo {
    Scanner sc = new Scanner(System.in);

    // Función recursiva para llenar ese vector
    public void llenarVector(int[] v, int pos) {
        if (pos < v.length) { // Caso base: cuando pos == tamaño del vector, se detiene
            System.out.print("Ingrese un número para la posición " + pos + ": ");
            v[pos] = sc.nextInt();

            // Llamada recursiva para la siguiente posición
            llenarVector(v, pos + 1);
        }
    }
}
