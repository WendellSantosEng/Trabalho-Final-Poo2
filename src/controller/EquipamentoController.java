package controller;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import model.Equipamento;
import Dao.EquipamentoDAO;
import java.awt.HeadlessException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import view.EquipamentoForm;

public class EquipamentoController {

    private final view.EquipamentoForm view;
    private final EquipamentoDAO dao;
    
    public EquipamentoController(EquipamentoForm view) {
        this.view = view;
        this.dao = new EquipamentoDAO();
    }

    public void inicializarEstadoInicial() {
        // Campo de código desativado inicialmente
        view.getjTxCodigoEquipamento().setEditable(false);
    }

    private boolean camposEstaoVazios() {
        return view.getjTxNomeEquipamento().getText().isBlank()
                && view.getjTxDescricaoEquipamento().getText().isBlank()
                && view.getjTxEstadoConservacaoEquipamento().getText().isBlank();
    }

    public void editarEquipamento() {
        JTextField codField = view.getjTxCodigoEquipamento();
        
        if (!codField.isEditable() && camposEstaoVazios()) {
            // Permitir digitar o código
            codField.setEditable(true);
            codField.requestFocus();
            JOptionPane.showMessageDialog(view, "Digite o código e clique em Editar novamente.");
            return;
        }

        try {
            int codigo = Integer.parseInt(codField.getText());
            Equipamento equipamento = dao.findById(codigo);

            if (equipamento != null) {
                preencherCamposComEquipamento(equipamento);
                codField.setEditable(false);
                JOptionPane.showMessageDialog(view, "Equipamento carregado para edição.");
            } else {
                JOptionPane.showMessageDialog(view, "Equipamento não encontrado.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Código inválido.");
        }
    }
    
    

    public void salvarEquipamento() {
    try {
        String nome = view.getjTxNomeEquipamento().getText();
        String descricao = view.getjTxDescricaoEquipamento().getText();
        String estado = view.getjTxEstadoConservacaoEquipamento().getText();
        
        // --- INÍCIO DA LÓGICA DE CONVERSÃO E VALIDAÇÃO DA DATA ---
        
        // 1. Pega a data como texto do formulário
        String dataAquisicaoStr = view.getjTxDataAquisicaoEquipamento().getText();

        // Validação dos campos, incluindo a string da data
        if (nome.isBlank() || descricao.isBlank() || dataAquisicaoStr.isBlank() || estado.isBlank()) {
            JOptionPane.showMessageDialog(view, "Preencha todos os campos antes de salvar.");
            return;
        }

        // 2. Define o formato que esperamos que o usuário digite (dd/MM/yyyy)
        DateTimeFormatter formatoBrasileiro = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        // 3. Tenta converter. Se o formato estiver errado, o código vai pular para o 'catch'
        LocalDate dataAquisicaoObj = LocalDate.parse(dataAquisicaoStr, formatoBrasileiro);
        
        // 4. Converte a data para o formato que o banco de dados entende ('YYYY-MM-DD')
        String dataAquisicaoParaBanco = dataAquisicaoObj.toString();
        
        // --- FIM DA LÓGICA DE CONVERSÃO ---

        String codigoTexto = view.getjTxCodigoEquipamento().getText();

        if (!codigoTexto.isBlank()) {
            // Atualização de um equipamento existente
            int codigo = Integer.parseInt(codigoTexto);
            // Usa a data JÁ CONVERTIDA para criar o objeto
            Equipamento equipamento = new Equipamento(codigo, nome, descricao, dataAquisicaoParaBanco, estado);
            dao.update(equipamento); // Supondo que você tenha um método update
            JOptionPane.showMessageDialog(view, "Equipamento atualizado com sucesso!");
        
        } else {
            // Inserção de um novo equipamento
            // Usa a data JÁ CONVERTIDA para criar o objeto
            Equipamento equipamento = new Equipamento(nome, descricao, dataAquisicaoParaBanco, estado); // Supondo que exista um construtor sem ID
            dao.insert(equipamento);
            JOptionPane.showMessageDialog(view, "Equipamento cadastrado com sucesso!");
        }

        // Se tudo deu certo, limpa os campos (opcional, mas recomendado)
        // limparCampos(); 

    } catch (DateTimeParseException e) {
        // Captura o erro se o formato da data estiver incorreto e mostra uma mensagem amigável
        JOptionPane.showMessageDialog(view, "Formato de Data de Aquisição inválido! Por favor, use DD/MM/AAAA.");
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(view, "O código do equipamento, se informado, deve ser um número.");
    } catch (Exception e) {
        // Captura outros erros gerais
        JOptionPane.showMessageDialog(view, "Erro ao salvar: " + e.getMessage());
        e.printStackTrace(); // Imprime o erro detalhado no console para você depurar
    }
}

    public void excluirEquipamento() {
        try {
            int codigo = Integer.parseInt(view.getjTxCodigoEquipamento().getText());
            dao.delete(codigo);
            JOptionPane.showMessageDialog(view, "Equipamento excluído com sucesso!");
            limparCampos();
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void preencherCamposComEquipamento(Equipamento eq) {
        view.getjTxCodigoEquipamento().setText(String.valueOf(eq.getIdEquipamento()));
        view.getjTxNomeEquipamento().setText(eq.getNome());
        view.getjTxDescricaoEquipamento().setText(eq.getDescricao());
        view.getjTxEstadoConservacaoEquipamento().setText(eq.getEstadoConservacao());
        view.getjTxDataAquisicaoEquipamento().setText(eq.getDataAquisicao());
    }

    private void limparCampos() {
        view.getjTxCodigoEquipamento().setText("");
        view.getjTxNomeEquipamento().setText("");
        view.getjTxDescricaoEquipamento().setText("");
        view.getjTxEstadoConservacaoEquipamento().setText("");
        view.getjTxCodigoEquipamento().setEditable(false);
        view.getjTxDataAquisicaoEquipamento().setText("");
    }
}
