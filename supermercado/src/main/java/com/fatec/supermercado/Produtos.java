/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fatec.supermercado;

/**
 *
 * @author fatec-dsm2
 */
public class Produtos {
    private String[] nome = new String[3];
    private double[] preco = new double[3];
    private int[] quantidade = new int[3];
    private int[] codigo = new int[3];
    
    private Produtos(Builder builder)
    {
        this.nome = builder.nome;
        this.preco = builder.preco;
        this.quantidade = builder.quantidade;
        this.codigo = builder.codigo;
    }
    
    public static class Builder
    {
        private String[] nome;
        private double[] preco;
        private int[] quantidade;
        private int[] codigo;
        
        public Builder nome(String[] nome){
            this.nome = nome;
            return this;
        }
        
        public Builder preco(double[] preco){
            this.preco = preco;
            return this;
        }
        
        public Builder quantidade(int[] quantidade){
            this.quantidade = quantidade;
            return this;
        }
        
        public Builder codigo(int[] codigo){
            this.codigo = codigo;
            return this;
        }
        
        public Produtos build(){
            return new Produtos(this);
        }
    }
    
    public void exibirProduto(){
        System.out.println("--- DETALHES DO PRODUTO ---");
        for(int i = 0; i < 3; i++){
                System.out.println
                    ("Nome: "+nome[i]+" \n"
                    +"Preco: "+preco[i]+" \n"
                    +"Em estoque: "+quantidade[i]+" \n"
                    +"Codigo: "+codigo[i]);
                
                System.out.println("---------------------");
        }
    }
    
    
}
