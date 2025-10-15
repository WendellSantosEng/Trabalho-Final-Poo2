package Dao;

import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import model.Instrutor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.Conexao;

public class InstrutorDAO {

    public Instrutor findById(int codigo) {
        String sql = "SELECT * FROM instrutor WHERE id_instrutor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Instrutor(
                    rs.getInt("id_instrutor"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("data_nascimento"),
                    rs.getString("telefone"),
                    rs.getString("email"),
                    rs.getString("especialidade"),
                    rs.getString("data_contratacao")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(Instrutor instrutor) {
        String sql = "UPDATE instrutor SET nome = ?, cpf = ?, data_nascimento = ?, telefone = ?, email = ?, especialidade = ?, data_contratacao = ? WHERE id_instrutor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, instrutor.getNome());
            stmt.setString(2, instrutor.getCpf());
            stmt.setString(3, instrutor.getData_nascimento());
            stmt.setString(4, instrutor.getTelefone());
            stmt.setString(5, instrutor.getEmail());
            stmt.setString(6, instrutor.getEspecialidade());
            stmt.setString(7, instrutor.getData_contratacao());
            stmt.setInt(8, instrutor.getId_instrutor());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insert(Instrutor instrutor) {
        String sql = "INSERT INTO instrutor (id_instrutor, nome, cpf, data_nascimento, telefone, email, especialidade, data_contratacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, instrutor.getId_instrutor());
            stmt.setString(2, instrutor.getNome());
            stmt.setString(3, instrutor.getCpf());
            stmt.setString(4, instrutor.getData_nascimento());
            stmt.setString(5, instrutor.getTelefone());
            stmt.setString(6, instrutor.getEmail());
            stmt.setString(7, instrutor.getEspecialidade());
            stmt.setString(8, instrutor.getData_contratacao());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int codigo) {
        String sql = "DELETE FROM instrutor WHERE id_instrutor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Instrutor> findAll() {
        List<Instrutor> lista = new ArrayList<>();
        String sql = "SELECT * FROM instrutor";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Instrutor i = new Instrutor(
                    rs.getInt("id_instrutor"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("data_nascimento"),
                    rs.getString("telefone"),
                    rs.getString("email"),
                    rs.getString("especialidade"),
                    rs.getString("data_contratacao")
                );
                lista.add(i);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
