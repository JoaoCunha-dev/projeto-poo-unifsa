package com.unifsa.poo;

public class Main {
    public static void main(String[] args) {

        Funcionario f = new Funcionario("João", 2000);
        f.exibeDados();

        System.out.println("------------------");

        Assistente a = new Assistente("Maria", 2500, 123);
        a.exibeDados();

        System.out.println("------------------");

        Tecnico t = new Tecnico("Carlos", 3000, 456, 500);
        System.out.println("Ganho anual Técnico: " + t.ganhoAnual());

        System.out.println("------------------");

        Administrativo adm = new Administrativo("Ana", 2800, 789, "noite", 300);
        System.out.println("Ganho anual Administrativo: " + adm.ganhoAnual());

        System.out.println();

        Ingresso i = new Ingresso(50);
        i.imprimeValor();

        VIP vip = new VIP(50, 20);
        System.out.println("Ingresso VIP: " + vip.valorTotal());

        Normal n = new Normal(50);
        n.imprimeTipo();

        CamaroteInferior ci = new CamaroteInferior(50, 30, "Setor A");
        ci.imprimeLocalizacao();
        System.out.println("Valor Camarote Inferior: " + ci.valorTotal());

        CamaroteSuperior cs = new CamaroteSuperior(50, 50);
        System.out.println("Valor Camarote Superior: " + cs.valorTotal());

        System.out.println();

        Novo novo = new Novo("Rua A", 200000, 20000);
        System.out.println("Imóvel Novo: " + novo.precoFinal());

        Velho velho = new Velho("Rua B", 150000, 15000);
        System.out.println("Imóvel Velho: " + velho.precoFinal());
    }
}