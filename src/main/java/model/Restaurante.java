package model;

import java.util.Scanner;

public class Restaurante extends Empresa {

    private String tipoComida;
    private double precoMedio;

    public Restaurante() {
        this("", 0, "", "", "", "", "", "");
    }

    public Restaurante(String tipoComida, double precoMedio, String nome, String endereco, String cidade, String estado, String cep, String fone) {
        super(nome, endereco, cidade, estado, cep, fone);
        this.tipoComida = tipoComida;
        this.precoMedio = precoMedio;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public double getPrecoMedio() {
        return precoMedio;
    }

    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }

    @Override
    public void ler() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Tipo de comida:");
        tipoComida = sc.nextLine();

        System.out.println("Preço médio:");
        precoMedio = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void imprimir() {
        System.out.println(tipoComida + "\n R$" + precoMedio);

    }
}
