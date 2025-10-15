package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; // IMPORT NECESSÁRIO PARA RETORNAR O ID
import java.util.ArrayList;
import java.util.List;
import model.Ficha;
import util.Conexao;


public class FichaDAO {

    public Ficha findById(int codigo) {
        String sql = "SELECT * FROM ficha WHERE id_ficha = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Ficha(
                    rs.getInt("id_ficha"),
                    rs.getInt("id_aluno"),
                    rs.getInt("id_instrutor"),
                    rs.getString("data_criacao"),
                    rs.getString("data_validade"),
                    rs.getString("objetivo"),
                    rs.getString("observacoes")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Object[]> findDetalhesExerciciosParaFicha(int idFicha) {
        List<Object[]> resultados = new ArrayList<>();

        // Este SQL usa JOIN para combinar as 3 tabelas em uma única consulta
        String sql = "SELECT e.nome, e.grupo_muscular, e.descricao, f.observacoes " +
                     "FROM ficha_exercicio fe " +
                     "JOIN exercicio e ON fe.id_exercicio = e.id_exercicio " +
                     "JOIN ficha f ON fe.id_ficha = f.id_ficha " +
                     "WHERE fe.id_ficha = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFicha);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Monta um array de objetos com os dados na mesma ordem das colunas da sua tabela
                Object[] linha = {
                    rs.getString("nome"),
                    rs.getString("grupo_muscular"),
                    rs.getString("descricao"),
                    rs.getString("observacoes") // A observação da ficha principal
                };
                resultados.add(linha);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }

    public void update(Ficha ficha) {
        String sql = "UPDATE ficha SET id_aluno = ?, id_instrutor = ?, data_criacao = ?, data_validade = ?, objetivo = ?, observacoes = ? WHERE id_ficha = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ficha.getId_aluno());
            stmt.setInt(2, ficha.getId_instrutor());
            stmt.setString(3, ficha.getData_criacao());
            stmt.setString(4, ficha.getData_validade());
            stmt.setString(5, ficha.getObjetivo());
            stmt.setString(6, ficha.getObservacoes());
            stmt.setInt(7, ficha.getId_ficha());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================== MÉTODO INSERT CORRIGIDO ==================
    /**
     * Insere uma nova ficha no banco de dados e retorna o ID gerado pelo banco.
     * @param ficha O objeto Ficha a ser inserido.
     * @return O ID (int) da ficha recém-criada, ou 0 se a inserção falhar.
     */
    public int insert(Ficha ficha) {
        // SQL ajustado para não enviar o id_ficha, deixando o banco criá-lo.
        String sql = "INSERT INTO ficha (id_aluno, id_instrutor, data_criacao, data_validade, objetivo, observacoes) VALUES (?, ?, ?, ?, ?, ?)";
        int idGerado = 0;

        try (Connection conn = Conexao.conectar();
             // Pedimos ao PreparedStatement para retornar as chaves (IDs) geradas pelo banco.
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, ficha.getId_aluno());
            stmt.setInt(2, ficha.getId_instrutor());
            stmt.setString(3, ficha.getData_criacao());
            stmt.setString(4, ficha.getData_validade());
            stmt.setString(5, ficha.getObjetivo());
            stmt.setString(6, ficha.getObservacoes());
            
            int linhasAfetadas = stmt.executeUpdate();

            // Se a inserção funcionou, pegamos o ID de volta
            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Retorna o ID que o banco gerou (ou 0 se deu erro)
        return idGerado;
    }
    // ================== FIM DA CORREÇÃO ==================

    public void delete(int codigo) {
        String sql = "DELETE FROM ficha WHERE id_ficha = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Ficha> findAll() {
        // ... seu código do findAll() está correto ...
        List<Ficha> lista = new ArrayList<>();
        String sql = "SELECT * FROM ficha";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Ficha f = new Ficha(
                    rs.getInt("id_ficha"),
                    rs.getInt("id_aluno"),
                    rs.getInt("id_instrutor"),
                    rs.getString("data_criacao"),
                    rs.getString("data_validade"),
                    rs.getString("objetivo"),
                    rs.getString("observacoes")
                );
                lista.add(f);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Ficha> findAllByAlunoId(int idAluno) {
        // ... seu código do findAllByAlunoId() está correto ...
        List<Ficha> lista = new ArrayList<>();
        String sql = "SELECT * FROM ficha WHERE id_aluno = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idAluno);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Ficha f = new Ficha(
                    rs.getInt("id_ficha"),
                    rs.getInt("id_aluno"),
                    rs.getInt("id_instrutor"),
                    rs.getString("data_criacao"),
                    rs.getString("data_validade"),
                    rs.getString("objetivo"),
                    rs.getString("observacoes")
                );
                lista.add(f);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}