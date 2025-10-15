/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Markin sk8
 */

public class Ficha {
    
    private int id_ficha;
    private int id_aluno;
    private int id_instrutor;
    private String data_criacao;
    private String data_validade;
    private String objetivo;
    private String observacoes;

    // Construtor vazio (necessário para manipulações genéricas)
    public Ficha() {
    }

    // Construtor completo
    public Ficha(int id_ficha, int id_aluno, int id_instrutor, String data_criacao, String data_validade, String objetivo, String observacoes) {
        this.id_ficha = id_ficha;
        this.id_aluno = id_aluno;
        this.id_instrutor = id_instrutor;
        this.data_criacao = data_criacao;
        this.data_validade = data_validade;
        this.objetivo = objetivo;
        this.observacoes = observacoes;
    }
    
    @Override
    public String toString() {
        // Este é o texto que aparecerá no ComboBox. Você pode personalizar como quiser.
        return "Ficha #" + getId_ficha() + " (" + getObjetivo() + ")";
    }

    // Getters e Setters
    public int getId_ficha() {
        return id_ficha;
    }

    public void setId_ficha(int id_ficha) {
        this.id_ficha = id_ficha;
    }

    public int getId_aluno() {
        return id_aluno;
    }

    public void setId_aluno(int id_aluno) {
        this.id_aluno = id_aluno;
    }

    public int getId_instrutor() {
        return id_instrutor;
    }

    public void setId_instrutor(int id_instrutor) {
        this.id_instrutor = id_instrutor;
    }

    public String getData_criacao() {
        return data_criacao;
    }

    public void setData_criacao(String data_criacao) {
        this.data_criacao = data_criacao;
    }

    public String getData_validade() {
        return data_validade;
    }

    public void setData_validade(String data_validade) {
        this.data_validade = data_validade;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
