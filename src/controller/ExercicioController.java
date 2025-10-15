package controller;

import Dao.EquipamentoDAO;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import model.Exercicio;
import Dao.ExercicioDAO;
import java.awt.HeadlessException;
import java.util.List;
import javax.swing.JComboBox;
import model.Equipamento;
import view.ExercicioForm;

public class ExercicioController {

    private final ExercicioForm view;
    private final ExercicioDAO dao;

    public ExercicioController(ExercicioForm view) {
        this.view = view;
        this.dao = new ExercicioDAO();
    }

    public void inicializarEstadoInicial() {
        view.getjTxCodigoExercicio().setEditable(false);
        view.getjTxNomeExercicio().setEditable(false);
        view.getjTxGrupoMuscular().setEditable(false);
        view.getjTxDescricaoExercicio().setEditable(false);
        view.getjCBEquipamentoIndicado().setEnabled(false);

        carregarEquipamentosNoCombo();
    }

    private void carregarEquipamentosNoCombo() {
        EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
        List<Equipamento> equipamentos = equipamentoDAO.findAll();  // lista de Equipamento, não Exercicio

        JComboBox comboBox = view.getjCBEquipamentoIndicado();
        comboBox.removeAllItems();

        for (Equipamento equipamento : equipamentos) {
            comboBox.addItem(equipamento);
        }
    }

    private boolean camposEstaoVazios() {
        return view.getjTxNomeExercicio().getText().isBlank()
                || view.getjTxGrupoMuscular().getText().isBlank()
                || view.getjTxDescricaoExercicio().getText().isBlank()
                || view.getjCBEquipamentoIndicado().getSelectedItem() == null;
    }

    public void editarExercicio() {
        JTextField codField = view.getjTxCodigoExercicio();

        if (!codField.isEditable() && camposEstaoVazios()) {
            codField.setEditable(true);
            codField.requestFocus();
            JOptionPane.showMessageDialog(view, "Digite o código e clique em Editar novamente.");
            return;
        }

        try {
            int codigo = Integer.parseInt(codField.getText());
            Exercicio exercicio = dao.findById(codigo);

            if (exercicio != null) {
                preencherCampos(exercicio);
                codField.setEditable(false);
                habilitarCampos(true);
                JOptionPane.showMessageDialog(view, "Exercício carregado para edição.");
            } else {
                JOptionPane.showMessageDialog(view, "Exercício não encontrado.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Código inválido.");
        }
    }

    public void salvarExercicio() {
        try {
            String nome = view.getjTxNomeExercicio().getText();
            String grupo = view.getjTxGrupoMuscular().getText();
            String descricao = view.getjTxDescricaoExercicio().getText();
            Equipamento equipamentoSelecionado = (Equipamento) view.getjCBEquipamentoIndicado().getSelectedItem();

            int idEquipamento = -1; // valor padrão para evitar erro

            if (equipamentoSelecionado != null) {
                idEquipamento = equipamentoSelecionado.getIdEquipamento();
            } else {
                JOptionPane.showMessageDialog(view, "Selecione um equipamento válido.");
                return;
            }

            if (camposEstaoVazios()) {
                JOptionPane.showMessageDialog(view, "Preencha todos os campos antes de salvar.");
                return;
            }

            String codigoTexto = view.getjTxCodigoExercicio().getText();
            if (!codigoTexto.isBlank()) {
                int codigo = Integer.parseInt(codigoTexto);
                Exercicio exercicio = new Exercicio(codigo, nome, grupo, descricao, idEquipamento);
                dao.update(exercicio);
                JOptionPane.showMessageDialog(view, "Exercício atualizado com sucesso!");
            } else {
                Exercicio exercicio = new Exercicio(nome, grupo, descricao, idEquipamento);
                dao.insert(exercicio);
                JOptionPane.showMessageDialog(view, "Exercício cadastrado com sucesso!");
            }

            limparCampos();
            habilitarCampos(false);

        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Erro ao salvar: " + e.getMessage());
        }
    }


    public void excluirExercicio() {
        try {
            int codigo = Integer.parseInt(view.getjTxCodigoExercicio().getText());
            dao.delete(codigo);
            JOptionPane.showMessageDialog(view, "Exercício excluído com sucesso!");
            limparCampos();
            habilitarCampos(false);
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void preencherCampos(Exercicio exercicio) {
        view.getjTxNomeExercicio().setText(exercicio.getNome());
        view.getjTxGrupoMuscular().setText(exercicio.getGrupo_muscular());
        view.getjTxDescricaoExercicio().setText(exercicio.getDescricao());
        view.getjTxCodigoExercicio().setText(String.valueOf(exercicio.getId_exercicio()));

        // Selecionar o equipamento certo no ComboBox
        JComboBox combo = view.getjCBEquipamentoIndicado();
        EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
        Equipamento equipamento = equipamentoDAO.findById(exercicio.getId_equipamento_preferencial());

        if (equipamento != null) {
            for (int i = 0; i < combo.getItemCount(); i++) {
                Equipamento item = (Equipamento) combo.getItemAt(i);
                if (item.getIdEquipamento() == equipamento.getIdEquipamento()) {
                    combo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void limparCampos() {
        view.getjTxCodigoExercicio().setText("");
        view.getjTxNomeExercicio().setText("");
        view.getjTxGrupoMuscular().setText("");
        view.getjTxDescricaoExercicio().setText("");
        view.getjCBEquipamentoIndicado().setSelectedIndex(-1);
    }

    private void habilitarCampos(boolean habilitar) {
        view.getjTxNomeExercicio().setEditable(habilitar);
        view.getjTxGrupoMuscular().setEditable(habilitar);
        view.getjTxDescricaoExercicio().setEditable(habilitar);
        view.getjCBEquipamentoIndicado().setEnabled(habilitar);
    }
}
