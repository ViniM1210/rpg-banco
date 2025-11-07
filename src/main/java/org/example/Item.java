package org.example;

public class Item {
    private String id;
    private String nome;
    private String descricao;
    private int poder;
    private String tipo;
    private int preco;

    public Item() {} // Construtor vazio necessário para o Firebase

    public Item(String nome, String descricao, int poder, String tipo, int preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.poder = poder;
        this.tipo = tipo;
        this.preco = preco;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }
}
