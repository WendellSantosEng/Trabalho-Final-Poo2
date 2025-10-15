package Dao;

import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import model.Exercicio;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.Conexao;

public class ExercicioDAO {

    public Exercicio findById(int codigo) {
        String sql = "SELECT * FROM exercicio WHERE id_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Exercicio(
                    rs.getInt("id_exercicio"),
                    rs.getString("nome"),
                    rs.getString("grupo_muscular"),
                    rs.getString("descricao"),
                    rs.getInt("id_equipamento_preferencial")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void update(Exercicio exercicio) {
        String sql = "UPDATE exercicio SET nome = ?, grupo_muscular = ?, descricao = ?, id_equipamento_preferencial = ? WHERE id_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, exercicio.getNome());
            stmt.setString(2, exercicio.getGrupo_muscular());
            stmt.setString(3, exercicio.getDescricao());
            stmt.setInt(4, exercicio.getId_equipamento_preferencial());
            stmt.setInt(5, exercicio.getId_exercicio());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insert(Exercicio exercicio) {
        String sql = "INSERT INTO exercicio (id_exercicio, nome, grupo_muscular, descricao, id_equipamento_preferencial) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, exercicio.getId_exercicio());
            stmt.setString(2, exercicio.getNome());
            stmt.setString(3, exercicio.getGrupo_muscular());
            stmt.setString(4, exercicio.getDescricao());
            stmt.setInt(5, exercicio.getId_equipamento_preferencial());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int codigo) {
        String sql = "DELETE FROM exercicio WHERE id_exercicio = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Exercicio> findAll() {
        List<Exercicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM exercicio";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Exercicio e = new Exercicio(
                    rs.getInt("id_exercicio"),
                    rs.getString("nome"),
                    rs.getString("grupo_muscular"),
                    rs.getString("descricao"),
                    rs.getInt("id_equipamento_preferencial")
                );
                lista.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public String getNomeEquipamentoPorId(int idEquipamento) {
        String sql = "SELECT nome FROM equipamento WHERE id_equipamento = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEquipamento);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("nome");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Desconhecido";
    }

}
