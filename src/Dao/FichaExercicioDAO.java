package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.FichaExercicio;
import util.Conexao;

public class FichaExercicioDAO {

    public FichaExercicio findById(int codigo) {
        String sql = "SELECT * FROM ficha_exercicio WHERE id_ficha_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // ATUALIZADO para o construtor de 3 parâmetros
                return new FichaExercicio(
                    rs.getInt("id_ficha_exercicio"),
                    rs.getInt("id_ficha"),
                    rs.getInt("id_exercicio")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ATUALIZADO para a nova estrutura mais simples
    public void update(FichaExercicio fichaExercicio) {
        // Agora só faz sentido poder alterar o exercício de uma ligação existente
        String sql = "UPDATE ficha_exercicio SET id_exercicio = ? WHERE id_ficha_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, fichaExercicio.getId_exercicio());
            stmt.setInt(2, fichaExercicio.getId_ficha_exercicio());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ATUALIZADO para a nova estrutura mais simples
    public void insert(FichaExercicio fichaExercicio) {
        // SQL corrigido: insere apenas os dois IDs de ligação
        String sql = "INSERT INTO ficha_exercicio (id_ficha, id_exercicio) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, fichaExercicio.getId_ficha());
            stmt.setInt(2, fichaExercicio.getId_exercicio());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int codigo) {
        String sql = "DELETE FROM ficha_exercicio WHERE id_ficha_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Object[]> findDetalhesExerciciosParaFicha(int idFicha) {
    List<Object[]> resultados = new ArrayList<>();
    
    // 1. A CONSULTA PRECISA TER O DATEDIFF
    String sql = "SELECT e.nome, e.grupo_muscular, e.descricao, f.observacoes, " +
                 "DATEDIFF(f.data_validade, CURDATE()) AS dias_restantes " +
                 "FROM ficha_exercicio fe " +
                 "JOIN exercicio e ON fe.id_exercicio = e.id_exercicio " +
                 "JOIN ficha f ON fe.id_ficha = f.id_ficha " +
                 "WHERE fe.id_ficha = ?";

    try (Connection conn = Conexao.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, idFicha);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            // 2. O ARRAY PRECISA TER 5 ELEMENTOS
            Object[] linha = {
                rs.getString("nome"),
                rs.getString("grupo_muscular"),
                rs.getString("descricao"),
                rs.getString("observacoes"),
                rs.getInt("dias_restantes") // <-- A 5ª informação
            };
            resultados.add(linha);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return resultados;
}

    public List<FichaExercicio> findAll() {
        List<FichaExercicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM ficha_exercicio";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // ATUALIZADO para o construtor de 3 parâmetros
                FichaExercicio fe = new FichaExercicio(
                    rs.getInt("id_ficha_exercicio"),
                    rs.getInt("id_ficha"),
                    rs.getInt("id_exercicio")
                );
                lista.add(fe);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<FichaExercicio> findAllByFichaId(int idFicha) {
        List<FichaExercicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM ficha_exercicio WHERE id_ficha = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFicha);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // ATUALIZADO para o construtor de 3 parâmetros
                FichaExercicio fe = new FichaExercicio(
                    rs.getInt("id_ficha_exercicio"),
                    rs.getInt("id_ficha"),
                    rs.getInt("id_exercicio")
                );
                lista.add(fe);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}