/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import controller.*;
/**
 *
 * @author dti
 */
public class Principal {
    public static void main(String[] args){
        int[][] matriz = new int[3][5];
        matriz = TrataMatriz.EncherInt(matriz);
        for(int i = 0; i < 3; i++){
            ThreadSoma thread = new ThreadSoma(matriz[i], i);
            thread.start();
        }
         
    }
}
