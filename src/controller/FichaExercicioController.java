package controller;

import Dao.FichaDAO;
import Dao.FichaExercicioDAO;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Ficha;
import view.FichaExercicioView;

/**
 * Controller unificado para gerenciar a tela FichaExercicioView.
 * @author P3nido
 * Refatorado por Parceiro de Programacao
 */
public class FichaExercicioController {

    private final FichaExercicioView view;
    private final FichaDAO fichaDAO;
    private final FichaExercicioDAO fichaExercicioDAO;
    
    // O ExercicioDAO não é mais necessário aqui, pois o JOIN já traz o nome

    public FichaExercicioController(FichaExercicioView view) {
        this.view = view;
        this.fichaDAO = new FichaDAO();
        this.fichaExercicioDAO = new FichaExercicioDAO();
    }
    
    /**
     * Ação do botão "Buscar". Pega o ID do aluno, busca suas fichas e preenche o ComboBox.
     */
    public void buscarFichasDoAluno() {
        try {
            int idAluno = Integer.parseInt(view.getTxIdAlunoBusca().getText());
            
            List<Ficha> fichasEncontradas = fichaDAO.findAllByAlunoId(idAluno);
            
            JComboBox<Object> comboBox = view.getCbFichas();
            comboBox.removeAllItems();
            
            DefaultTableModel tableModel = (DefaultTableModel) view.getTabelaExercicios().getModel();
            tableModel.setRowCount(0);

            if (fichasEncontradas.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Nenhuma ficha de treino encontrada para este aluno.");
            } else {
                comboBox.addItem("Selecione uma ficha...");
                for (Ficha ficha : fichasEncontradas) {
                    comboBox.addItem(ficha);    
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Por favor, digite um ID de aluno válido (apenas números).");
        }
    }

    // ================== MÉTODO ATUALIZADO E SIMPLIFICADO ==================
    /**
     * Ação disparada quando o usuário seleciona uma ficha no ComboBox.
     * Agora usa o novo método do DAO para preencher a tabela de forma eficiente.
     */
    public void carregarExerciciosDaFichaSelecionada() {
        Object itemSelecionado = view.getCbFichas().getSelectedItem();
        
        DefaultTableModel tableModel = (DefaultTableModel) view.getTabelaExercicios().getModel();
        tableModel.setRowCount(0); // Limpa a tabela antes de carregar novos dados
        
        // Verifica se o item selecionado é um objeto Ficha (e não o texto "Selecione...")
        if (itemSelecionado instanceof Ficha) {
            Ficha fichaSelecionada = (Ficha) itemSelecionado;
            int idFicha = fichaSelecionada.getId_ficha();
            
            // 1. Chama o novo método superpoderoso do DAO que já traz tudo pronto
            List<Object[]> dadosParaTabela = fichaExercicioDAO.findDetalhesExerciciosParaFicha(idFicha);
            
            // 2. Adiciona cada linha retornada diretamente na tabela da view
            for (Object[] linha : dadosParaTabela) {
                tableModel.addRow(linha);
            }
        }
    }
    // ================== FIM DA ATUALIZAÇÃO ==================
}