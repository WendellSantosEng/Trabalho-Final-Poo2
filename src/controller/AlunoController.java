package controller;

import Dao.AlunoDAO;
import java.awt.HeadlessException;
import javax.swing.JOptionPane;
import model.Aluno;
import view.AlunoForm;

// Imports para lidar com datas
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author P3nido
 */
public class AlunoController {

    private final AlunoForm view;
    private final AlunoDAO dao;

    public AlunoController(AlunoForm view) {
        this.view = view;
        this.dao = new AlunoDAO();
    }

    public void inicializarEstadoInicial() {
        limparCampos();
    }

    public void salvarAluno() {
        String nome = view.getjTxNomeAluno().getText();
        String cpf = view.getjTxCpfAluno().getText();
        String dataNascimentoString = view.getjTxDataNascimentoAluno().getText(); 
        String telefone = view.getjTxTelefoneAluno().getText();
        String email = view.getjTxEmailAluno().getText();
        String endereco = view.getjTxEnderecoAluno().getText();

        if (nome.isBlank() || cpf.isBlank() || dataNascimentoString.isBlank()) {
            JOptionPane.showMessageDialog(view, "Os campos Nome, CPF e Data de Nascimento são obrigatórios.");
            return;
        }

        try {
            // Converte a data de nascimento para o formato do banco (YYYY-MM-DD)
            DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate objetoDataNascimento = LocalDate.parse(dataNascimentoString, formatoEntrada);
            String dataNascimentoParaBanco = objetoDataNascimento.toString();

            int id = 0;
            if (!view.getjTxCodigoAluno().getText().isBlank()) {
                id = Integer.parseInt(view.getjTxCodigoAluno().getText());
            }

            // Gera a data de matrícula no formato do banco
            String dataMatriculaBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd").format(LocalDate.now());

            // Cria o objeto aluno
            Aluno aluno = new Aluno(id, nome, cpf, dataNascimentoParaBanco, telefone, email, endereco, dataMatriculaBanco);

            if (id == 0) {
                dao.insert(aluno);
                JOptionPane.showMessageDialog(view, "Aluno cadastrado com sucesso!");
            } else {
                dao.update(aluno);
                JOptionPane.showMessageDialog(view, "Aluno atualizado com sucesso!");
            }
            limparCampos();

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(view, "Erro: Formato de Data de Nascimento inválido! Por favor, use DD/MM/AAAA.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Erro: O código do aluno parece ser inválido.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Erro ao salvar aluno: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void editarAluno() {
        if (!view.getjTxCodigoAluno().isEditable()) {
            view.getjTxCodigoAluno().setEditable(true);
            view.getjTxCodigoAluno().requestFocus();
            JOptionPane.showMessageDialog(view, "Digite o código do aluno que deseja editar e clique em 'Editar' novamente.");
            return;
        }
        try {
            int idParaBuscar = Integer.parseInt(view.getjTxCodigoAluno().getText());
            Aluno aluno = dao.findById(idParaBuscar);

            if (aluno != null) {
                preencherCamposComAluno(aluno);
                view.getjTxCodigoAluno().setEditable(false);
                JOptionPane.showMessageDialog(view, "Aluno carregado para edição.");
            } else {
                JOptionPane.showMessageDialog(view, "Aluno com o código informado não foi encontrado.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Código inválido. Digite apenas números.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Erro ao buscar aluno: " + e.getMessage());
        }
    }

    public void excluirAluno() {
        if (view.getjTxCodigoAluno().getText().isBlank()) {
            JOptionPane.showMessageDialog(view, "Nenhum aluno carregado para exclusão. Use a função 'Editar' para carregar um aluno primeiro.");
            return;
        }
        try {
            int id = Integer.parseInt(view.getjTxCodigoAluno().getText());
            int resposta = JOptionPane.showConfirmDialog(view, "Tem certeza que deseja excluir este aluno?", "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION);
            
            if (resposta == JOptionPane.YES_OPTION) {
                dao.delete(id);
                JOptionPane.showMessageDialog(view, "Aluno excluído com sucesso!");
                limparCampos();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Código inválido.");
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(view, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void preencherCamposComAluno(Aluno aluno) {
        view.getjTxCodigoAluno().setText(String.valueOf(aluno.getId_aluno()));
        view.getjTxNomeAluno().setText(aluno.getNome());
        view.getjTxCpfAluno().setText(aluno.getCpf());
        view.getjTxTelefoneAluno().setText(aluno.getTelefone());
        view.getjTxEmailAluno().setText(aluno.getEmail());
        view.getjTxEnderecoAluno().setText(aluno.getEndereco());

        // Formata as datas do bacno
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNasc = LocalDate.parse(aluno.getData_nascimento());
            view.getjTxDataNascimentoAluno().setText(dataNasc.format(formato));
            
            
        } catch(Exception e) {
            // Se tiver erro , exibe apenas o que veio do banco
            view.getjTxDataNascimentoAluno().setText(aluno.getData_nascimento());
        }
    }

    private void limparCampos() {
        view.getjTxCodigoAluno().setText("");
        view.getjTxCodigoAluno().setEditable(false);
        view.getjTxNomeAluno().setText("");
        view.getjTxCpfAluno().setText("");
        view.getjTxDataNascimentoAluno().setText("");
        view.getjTxTelefoneAluno().setText("");
        view.getjTxEmailAluno().setText("");
        view.getjTxEnderecoAluno().setText("");
        view.getjTxNomeAluno().requestFocus();
    }
}