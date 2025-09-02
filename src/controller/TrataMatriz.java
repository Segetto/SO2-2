/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dti
 */
public class TrataMatriz {
    public static int[][] EncherInt(int[][] m){
        int altura = m.length;
        System.out.println(altura);
        int largura = m[0].length;
        System.out.println(largura);
        for(int i = 0 ; i < altura ; i++){
            for(int j = 0 ; j < largura ; j++){
               m[i][j] = (int)(Math.random() * 100) + 1;
            }
        }
        
        return m;
    }
    public static void SomaVetor(int[] v, int c){
        int soma = 0;
        for(int n : v){
            soma+=n;
        }
        System.out.println(c + "° --> " + soma);
    }
}
