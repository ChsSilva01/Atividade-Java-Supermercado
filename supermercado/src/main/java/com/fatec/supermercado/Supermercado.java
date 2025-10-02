/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fatec.supermercado;

import java.util.Scanner;

/**
 *
 * @author fatec-dsm2
 */
public class Supermercado {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        
        String[] nome = new String[3];
        double[] preco = new double[3];
        int[] quantidade = new int[3];
        int[] codigo = new int[3];
        
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 4; j++){
                switch(j){
                    case 0:
                        System.out.println("Digite o nome do produto: ");
                        nome[i] = read.nextLine();
                        break;
                    case 1:
                        System.out.println("Digite o preco do produto: ");
                        preco[i] = read.nextDouble();
                        break;
                    case 2:
                        System.out.println("Digite a quantidade do produto: ");
                        quantidade[i] = read.nextInt();
                        break;
                    case 3:
                        System.out.println("Digite o código do produto: ");
                        codigo[i] = read.nextInt();
                        read.nextLine();
                        break;
                }
            }
        }
        
        Produtos pro = new Produtos.Builder()
                .nome(nome)
                .preco(preco)
                .quantidade(quantidade)
                .codigo(codigo)
                .build();
        
        pro.exibirProduto();
        
    }
}
