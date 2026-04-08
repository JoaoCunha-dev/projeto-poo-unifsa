package com.unifsa.poo;

public class Velho extends Imobiliaria {
    private double desconto;

    public Velho(String endereco, double preco, double desconto) {
        super(endereco, preco);
        this.desconto = desconto;
    }

    public double precoFinal() {
        return preco - desconto;
    }
}