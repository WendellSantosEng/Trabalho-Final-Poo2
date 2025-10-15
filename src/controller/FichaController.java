package controller;

import Dao.ExercicioDAO;
import Dao.FichaDAO;
import Dao.FichaExercicioDAO;
import java.awt.HeadlessException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Exercicio;
import model.Ficha;
import model.FichaExercicio;
import view.FichaForm;

/**
 * Controller para gerenciar a tela FichaForm (versão "tudo-em-um").
 * @author P3nido
 * Refatorado por Parceiro de Programacao
 */
public class FichaController {

    private final FichaForm view;
    private final FichaDAO fichaDAO;
    private final FichaExercicioDAO fichaExercicioDAO;
    private final ExercicioDAO exercicioDAO;

    public FichaController(FichaForm view) {
        this.view = view;
        this.fichaDAO = new FichaDAO();
        this.fichaExercicioDAO = new FichaExercicioDAO();
        this.exercicioDAO = new ExercicioDAO();
    }

    public void inicializarEstadoInicial() {
        limparCampos();
    }

    /**
     * ATUALIZADO: Pede apenas o ID do exercício e adiciona na tabela da tela.
     */
    public void adicionarExercicioNaTabela() {
        String idExercicioStr = JOptionPane.showInputDialog(view, "Digite o ID do Exercício a ser adicionado:", "Adicionar Exercício", JOptionPane.PLAIN_MESSAGE);
        if (idExercicioStr == null || idExercicioStr.isBlank()) {
            return; // Usuário cancelou
        }

        try {
            int idExercicio = Integer.parseInt(idExercicioStr);
            Exercicio exercicio = exercicioDAO.findById(idExercicio);

            if (exercicio == null) {
                JOptionPane.showMessageDialog(view, "Exercício com ID " + idExercicio + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // As perguntas sobre séries, repetições e carga foram REMOVIDAS.

            // Adiciona apenas o ID e o Nome do exercício na tabela da tela.
            view.getTabelaExerciciosModel().addRow(new Object[]{
                exercicio.getId_exercicio(),
                exercicio.getNome()
                // As outras colunas foram removidas.
            });

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "ID do exercício inválido. Digite apenas números.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Remove a linha selecionada da JTable de exercícios na tela.
     * (Este método não precisa de alterações)
     */
    public void removerExercicioDaTabela() {
        int linhaSelecionada = view.getTabelaExercicios().getSelectedRow();
        if (linhaSelecionada >= 0) {
            view.getTabelaExerciciosModel().removeRow(linhaSelecionada);
        } else {
            JOptionPane.showMessageDialog(view, "Selecione um exercício na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * ATUALIZADO: Salva a ficha principal e depois as ligações simples com os exercícios.
     */
    public void salvarFichaCompleta() {
        // ... (código para pegar dados principais da ficha continua o mesmo)
        String idAlunoStr = view.getjTxIdAluno().getText();
        String idInstrutorStr = view.getjTxIdInstrutor().getText();
        String dataValidadeStr = view.getjTxDataValidade().getText();
        String objetivo = view.getjTxObjetivo().getText();
        String observacoes = view.getjTaObservacoes().getText();

        if (idAlunoStr.isBlank() || idInstrutorStr.isBlank() || dataValidadeStr.isBlank()) {
            JOptionPane.showMessageDialog(view, "Preencha os campos de ID do Aluno, ID do Instrutor e Data de Validade.");
            return;
        }

        if (view.getTabelaExerciciosModel().getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "Adicione pelo menos um exercício à ficha antes de salvar.");
            return;
        }

        try {
            // ETAPA 1: Salvar a Ficha "Mestre" e pegar o ID de volta
            int idAluno = Integer.parseInt(idAlunoStr);
            int idInstrutor = Integer.parseInt(idInstrutorStr);
            String dataValidadeParaBanco = LocalDate.parse(dataValidadeStr, DateTimeFormatter.ofPattern("dd/MM/yyyy")).toString();
            String dataCriacaoParaBanco = LocalDate.now().toString();
            
            Ficha fichaMestre = new Ficha(0, idAluno, idInstrutor, dataCriacaoParaBanco, dataValidadeParaBanco, objetivo, observacoes);
            int novoIdFicha = fichaDAO.insert(fichaMestre);

            if (novoIdFicha == 0) {
                JOptionPane.showMessageDialog(view, "Erro: Não foi possível criar a ficha principal no banco de dados.");
                return;
            }

            // ETAPA 2: Salvar as ligações "Detalhe"
            DefaultTableModel tableModel = view.getTabelaExerciciosModel();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                int idExercicio = (int) tableModel.getValueAt(i, 0); // Pega o ID da primeira coluna da tabela
                
                // A criação do objeto FichaExercicio agora é muito mais simples
                FichaExercicio item = new FichaExercicio(novoIdFicha, idExercicio);
                
                fichaExercicioDAO.insert(item);
            }

            JOptionPane.showMessageDialog(view, "Ficha #" + novoIdFicha + " e seus " + tableModel.getRowCount() + " exercícios foram salvos com sucesso!");
            limparCampos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Ocorreu um erro geral ao salvar a ficha: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void limparCampos() {
        // ... (código do limparCampos continua o mesmo, mas precisa limpar a nova tabela)
        view.getjTxIdFicha().setText("");
        view.getjTxIdAluno().setText("");
        view.getjTxIdInstrutor().setText("");
        view.getjTxDataValidade().setText("");
        view.getjTxObjetivo().setText("");
        view.getjTaObservacoes().setText("");
        view.getTabelaExerciciosModel().setRowCount(0); // Limpa a tabela de exercícios
        view.getjTxDataCriacao().setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
    
    public void editarFicha() { /* Lógica de edição precisa ser repensada para o novo fluxo */ }
    public void excluirFicha() { /* ... */ }
}