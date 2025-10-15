package Dao;

import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import model.Equipamento;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.Conexao;

public class EquipamentoDAO {

    public Equipamento findById(int codigo) {
        String sql = "SELECT * FROM equipamento WHERE id_equipamento = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Equipamento(
                    rs.getInt("id_equipamento"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("data_aquisicao"),
                    rs.getString("estado_conservacao")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void update(Equipamento equipamento) {
        String sql = "UPDATE equipamento SET nome = ?, descricao = ?, data_aquisicao = ?, estado_conservacao = ? WHERE id_equipamento = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getDescricao());
            stmt.setString(3, equipamento.getDataAquisicao());
            stmt.setString(4, equipamento.getEstadoConservacao());
            stmt.setInt(5, equipamento.getIdEquipamento());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insert(Equipamento equipamento) {
        String sql = "INSERT INTO equipamento (nome, descricao, data_aquisicao, estado_conservacao) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getDescricao());
            stmt.setString(3, equipamento.getDataAquisicao());
            stmt.setString(4, equipamento.getEstadoConservacao());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void delete(int codigo) {
        String sql = "DELETE FROM equipamento WHERE id_equipamento = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Equipamento> findAll() {
        List<Equipamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipamento";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Equipamento e = new Equipamento(
                    rs.getInt("id_equipamento"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("data_aquisicao"),
                    rs.getString("estado_conservacao")
                );
                lista.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
