/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg5x5matriz;

/**
 *
 * @author PERSONAL
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   int[][] matriz = new int[5][5];
        int valor = 1;
        // Llenar la matriz automáticamente
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = valor;
                valor++;}}
        // Mostrar la matriz
        System.out.println("Matriz generada:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t"); }
            System.out.println();}
    }
    
}
