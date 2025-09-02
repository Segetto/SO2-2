/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dti
 */
public class ThreadSoma extends Thread{
    private int[] vetor;
    private int coluna;
    public ThreadSoma(int[] vetor, int coluna){
        this.vetor = vetor;
        this.coluna = coluna;
    }
    @Override
    public void run(){
        TrataMatriz.SomaVetor(vetor, coluna);
    }
}
