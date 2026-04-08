package com.unifsa.poo;

public class Imobiliaria {
    protected String endereco;
    protected double preco;

    public Imobiliaria(String endereco, double preco) {
        this.endereco = endereco;
        this.preco = preco;
    }

    public void exibirDados() {
        System.out.println("Endereço: " + endereco);
        System.out.println("Preço: " + preco);
    }
}