/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author ZHARICK
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   int[] vector = new int[5]; // Vector de tamaño 5

        // Creamos el objeto de la clase Recursivo
        Recursivo r = new Recursivo();

        // Llamamos la función recursiva para llenar el vector
        r.llenarVector(vector, 0);

        // Mostramos el vector
        System.out.println("Vector lleno con recursividad:");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + " ");
        }
    }
}
