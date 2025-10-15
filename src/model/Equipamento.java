package model;

public class Equipamento {
    private int idEquipamento;
    private String nome;
    private String descricao;
    private String dataAquisicao;
    private String estadoConservacao;
    

    // getters e setters...

    @Override
    public String toString() {
        return this.nome;  // Assim o combo mostra o nome, não o objeto inteiro ou o ID
    }

    // Construtor vazio (necessário para manipulações genéricas)
    public Equipamento() {
    }

    // Construtor com ID
    public Equipamento(int idEquipamento, String nome, String descricao, String dataAquisicao, String estadoConservacao) {
        this.idEquipamento = idEquipamento;
        this.nome = nome;
        this.descricao = descricao;
        this.dataAquisicao = dataAquisicao;
        this.estadoConservacao = estadoConservacao;
    }

    // Construtor sem ID (para INSERT)
    public Equipamento(String nome, String descricao, String dataAquisicao, String estadoConservacao) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataAquisicao = dataAquisicao;
        this.estadoConservacao = estadoConservacao;
    }


    // Getters e Setters
    public int getIdEquipamento() {
        return idEquipamento;
    }

    public void setIdEquipamento(int idEquipamento) {
        this.idEquipamento = idEquipamento;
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

    public String getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(String dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public void setEstadoConservacao(String estadoConservacao) {
        this.estadoConservacao = estadoConservacao;
    }
}
