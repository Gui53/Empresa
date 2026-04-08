package model;

import java.util.Scanner;

public class Empresa {

    private String nome;
    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private String fone;

    public Empresa() {
        this("", "", "", "", "", "");
    }

    public Empresa(String nome, String endereco, String cidade, String estado, String cep, String fone) {
        this.nome = nome;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.fone = fone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }

    public void ler() {

        Scanner sc = new Scanner(System.in);

        System.out.println("nome da empresa:");
        nome = sc.nextLine();

        System.out.println("endereco da empresa:");
        endereco = sc.nextLine();

        System.out.println("Cidade da empresa:");
        cidade = sc.nextLine();

        System.out.println("Estado da empresa:");
        estado = sc.nextLine();

        System.out.println("CEP da empresa:");
        cep = sc.nextLine();

        System.out.println("Telefone da empresa:");
        fone = sc.nextLine();
    }

    public void imprimir() {
        System.out.println(nome + "\n" + endereco + "\n" + estado + "\n" + cep + "\n" + fone);

    }

}
