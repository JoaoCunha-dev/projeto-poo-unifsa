package com.unifsa.poo;

public class VIP extends Ingresso {
    private double adicional;

    public VIP(double valor, double adicional) {
        super(valor);
        this.adicional = adicional;
    }

    public double getAdicional() {
        return adicional;
    }

    public double valorTotal() {
        return getValor() + adicional;
    }
}