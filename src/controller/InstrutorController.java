package controller;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import model.Instrutor;
import Dao.InstrutorDAO;
import java.awt.HeadlessException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import view.InstrutorForm;

public class InstrutorController {

    private final InstrutorForm view;
    private final InstrutorDAO dao;

    public InstrutorController(InstrutorForm view) {
        this.view = view;
        this.dao = new InstrutorDAO();
    }

    public void inicializarEstadoInicial() {
        view.getjTxCodigoInstrutor().setEditable(false);
    }

    private boolean camposEstaoVazios() {
        return view.getjTxNomeInstrutor().getText().isBlank()
                && view.getjTxCpfInstrutor().getText().isBlank()
                && view.getjTxDataNascimentoInstrutor().getText().isBlank()
                && view.getjTxTelefone().getText().isBlank()
                && view.getjTxEmail().getText().isBlank()
                && view.getjTxEspecialidade().getText().isBlank()
                && view.getjTxDataContratacao().getText().isBlank();
    }

    public void editarInstrutor() {
        JTextField codField = view.getjTxCodigoInstrutor();

        if (!codField.isEditable() && camposEstaoVazios()) {
            codField.setEditable(true);
            codField.requestFocus();
            JOptionPane.showMessageDialog(view, "Digite o código e clique em Editar novamente.");
            return;
        }

        try {
            int codigo = Integer.parseInt(codField.getText());
            Instrutor instrutor = dao.findById(codigo);

            if (instrutor != null) {
                preencherCampos(instrutor);
                codField.setEditable(false);
                JOptionPane.showMessageDialog(view, "Instrutor carregado para edição.");
            } else {
                JOptionPane.showMessageDialog(view, "Instrutor não encontrado.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Código inválido.");
        }
    }

    public void salvarInstrutor() {
    try {
        // Pega os dados dos campos de texto da tela
        String nome = view.getjTxNomeInstrutor().getText();
        String cpf = view.getjTxCpfInstrutor().getText();
        String telefone = view.getjTxTelefone().getText();
        String email = view.getjTxEmail().getText();
        String especialidade = view.getjTxEspecialidade().getText();
        String dataNascimentoStr = view.getjTxDataNascimentoInstrutor().getText();
        String dataContratacaoStr = view.getjTxDataContratacao().getText();

        // Validação de campos em branco
        if (nome.isBlank() || cpf.isBlank() || dataNascimentoStr.isBlank()
                || telefone.isBlank() || email.isBlank()
                || especialidade.isBlank() || dataContratacaoStr.isBlank()) {
            JOptionPane.showMessageDialog(view, "Preencha todos os campos antes de salvar.");
            return;
        }

        // --- INÍCIO DA LÓGICA DE CONVERSÃO E VALIDAÇÃO DAS DATAS ---
        
        DateTimeFormatter formatoBrasileiro = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        // 1. Converte a Data de Nascimento para o formato do banco (YYYY-MM-DD)
        LocalDate dataNascimentoObj = LocalDate.parse(dataNascimentoStr, formatoBrasileiro);
        String dataNascimentoParaBanco = dataNascimentoObj.toString();
        
        // 2. Converte a Data de Contratação para o formato do banco (YYYY-MM-DD)
        LocalDate dataContratacaoObj = LocalDate.parse(dataContratacaoStr, formatoBrasileiro);
        String dataContratacaoParaBanco = dataContratacaoObj.toString();

        // --- FIM DA LÓGICA ---

        String codigoTexto = view.getjTxCodigoInstrutor().getText();
        Instrutor instrutor;

        if (!codigoTexto.isBlank()) {
            int codigo = Integer.parseInt(codigoTexto);
            // Usa as datas JÁ CONVERTIDAS para criar o objeto
            instrutor = new Instrutor(codigo, nome, cpf, dataNascimentoParaBanco, telefone, email, especialidade, dataContratacaoParaBanco);
            dao.update(instrutor);
            JOptionPane.showMessageDialog(view, "Instrutor atualizado com sucesso!");
        } else {
            // Usa as datas JÁ CONVERTIDAS para criar o objeto
            instrutor = new Instrutor(nome, cpf, dataNascimentoParaBanco, telefone, email, especialidade, dataContratacaoParaBanco);
            dao.insert(instrutor);
            JOptionPane.showMessageDialog(view, "Instrutor cadastrado com sucesso!");
        }

    } catch (DateTimeParseException e) {
        // NOVO BLOCO CATCH: Captura o erro se o formato da data estiver incorreto e mostra uma mensagem amigável
        JOptionPane.showMessageDialog(view, "Formato de data inválido! Por favor, use DD/MM/AAAA.");
    } catch (HeadlessException | NumberFormatException e) {
        // Captura outros erros, como o de ID inválido
        JOptionPane.showMessageDialog(view, "Erro ao salvar: " + e.getMessage());
    }
}

    public void excluirInstrutor() {
        try {
            int codigo = Integer.parseInt(view.getjTxCodigoInstrutor().getText());
            dao.delete(codigo);
            JOptionPane.showMessageDialog(view, "Instrutor excluído com sucesso!");
            limparCampos();
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void preencherCampos(Instrutor instrutor) {
        view.getjTxCodigoInstrutor().setText(String.valueOf(instrutor.getId_instrutor()));
        view.getjTxNomeInstrutor().setText(instrutor.getNome());
        view.getjTxCpfInstrutor().setText(instrutor.getCpf());
        view.getjTxDataNascimentoInstrutor().setText(instrutor.getData_contratacao());
        view.getjTxTelefone().setText(instrutor.getTelefone());
        view.getjTxEmail().setText(instrutor.getEmail());
        view.getjTxEspecialidade().setText(instrutor.getEspecialidade());
        view.getjTxDataContratacao().setText(instrutor.getData_contratacao());
    }

    private void limparCampos() {
        view.getjTxCodigoInstrutor().setText("");
        view.getjTxNomeInstrutor().setText("");
        view.getjTxCpfInstrutor().setText("");
        view.getjTxDataNascimentoInstrutor().setText("");
        view.getjTxTelefone().setText("");
        view.getjTxEmail().setText("");
        view.getjTxEspecialidade().setText("");
        view.getjTxDataContratacao().setText("");
        view.getjTxCodigoInstrutor().setEditable(false);
    }
}
