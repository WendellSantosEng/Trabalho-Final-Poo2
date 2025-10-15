package model;

/**
 * Representa a ligação pura entre uma Ficha e um Exercício.
 * @author Markin sk8
 * Refatorado por Parceiro de Programacao
 */
public class FichaExercicio {
    
    // Atributos que espelham as 3 colunas da nova tabela
    private int id_ficha_exercicio;
    private int id_ficha;
    private int id_exercicio;

    /**
     * Construtor vazio.
     */
    public FichaExercicio() {
    }

    /**
     * Construtor para criar um novo registro (ligação) antes de salvar no banco.
     * Não inclui o id_ficha_exercicio, que será gerado pelo banco.
     */
    public FichaExercicio(int id_ficha, int id_exercicio) {
        this.id_ficha = id_ficha;
        this.id_exercicio = id_exercicio;
    }

    /**
     * Construtor completo, usado para reconstruir um objeto vindo do banco de dados.
     */
    public FichaExercicio(int id_ficha_exercicio, int id_ficha, int id_exercicio) {
        this.id_ficha_exercicio = id_ficha_exercicio;
        this.id_ficha = id_ficha;
        this.id_exercicio = id_exercicio;
    }

    // --- Getters e Setters para os 3 atributos restantes ---

    public int getId_ficha_exercicio() {
        return id_ficha_exercicio;
    }

    public void setId_ficha_exercicio(int id_ficha_exercicio) {
        this.id_ficha_exercicio = id_ficha_exercicio;
    }

    public int getId_ficha() {
        return id_ficha;
    }

    public void setId_ficha(int id_ficha) {
        this.id_ficha = id_ficha;
    }



    public int getId_exercicio() {
        return id_exercicio;
    }

    public void setId_exercicio(int id_exercicio) {
        this.id_exercicio = id_exercicio;
    }
}