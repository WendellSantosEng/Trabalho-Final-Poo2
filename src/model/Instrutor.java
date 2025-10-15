/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Markin sk8
 */

public class Instrutor {
    
    private int id_instrutor;
    private String nome;
    private String cpf;
    private String data_nascimento;
    private String telefone;
    private String email;
    private String especialidade;
    private String data_contratacao;

    // Construtor vazio (necessário para manipulações genéricas)
    public Instrutor() {
    }

    // Construtor completo
    public Instrutor(int id_instrutor, String nome, String cpf, String data_nascimento, String telefone, String email, String especialidade, String data_contratacao) {
        this.id_instrutor = id_instrutor;
        this.nome = nome;
        this.cpf = cpf;
        this.data_nascimento = data_nascimento;
        this.telefone = telefone;
        this.email = email;
        this.especialidade = especialidade;
        this.data_contratacao = data_contratacao;
    }
    
    public Instrutor(String nome, String cpf, String data_nascimento, String telefone, String email, String especialidade, String data_contratacao) {
        this.nome = nome;
        this.cpf = cpf;
        this.data_nascimento = data_nascimento;
        this.telefone = telefone;
        this.email = email;
        this.especialidade = especialidade;
        this.data_contratacao = data_contratacao;
    }

    // Getters e Setters
    public int getId_instrutor() {
        return id_instrutor;
    }

    public void setId_instrutor(int id_instrutor) {
        this.id_instrutor = id_instrutor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(String data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getData_contratacao() {
        return data_contratacao;
    }

    public void setData_contratacao(String data_contratacao) {
        this.data_contratacao = data_contratacao;
    }
}
