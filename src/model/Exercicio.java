/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Markin sk8
 */

public class Exercicio {
    
    private int id_exercicio;
    private String nome;
    private String grupo_muscular;
    private String descricao;
    private int id_equipamento_preferencial;

    // Construtor vazio (necessário para manipulações genéricas)
    public Exercicio() {
    }

    // Construtor completo
    public Exercicio(int id_exercicio, String nome, String grupo_muscular, String descricao, int id_equipamento_preferencial) {
        this.id_exercicio = id_exercicio;
        this.nome = nome;
        this.grupo_muscular = grupo_muscular;
        this.descricao = descricao;
        this.id_equipamento_preferencial = id_equipamento_preferencial;
    }
    
    public Exercicio(String nome, String grupo_muscular, String descricao, int id_equipamento_preferencial) {
        this.nome = nome;
        this.grupo_muscular = grupo_muscular;
        this.descricao = descricao;
        this.id_equipamento_preferencial = id_equipamento_preferencial;
    }

    // Getters e Setters
    public int getId_exercicio() {
        return id_exercicio;
    }

    public void setId_exercicio(int id_exercicio) {
        this.id_exercicio = id_exercicio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGrupo_muscular() {
        return grupo_muscular;
    }

    public void setGrupo_muscular(String grupo_muscular) {
        this.grupo_muscular = grupo_muscular;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getId_equipamento_preferencial() {
        return id_equipamento_preferencial;
    }

    public void setId_equipamento_preferencial(int id_equipamento_preferencial) {
        this.id_equipamento_preferencial = id_equipamento_preferencial;
    }
}

