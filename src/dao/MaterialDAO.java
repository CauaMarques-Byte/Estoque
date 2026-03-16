package dao;

import Config.DataBaseConnection;
import Model.Materiais;

import java.sql.PreparedStatement;
import java.sql.Connection;

public class MaterialDAO {

    public void salvar(Materiais materiais) {
        String sql = "INSERT INTO materiais (nome, quantidade, setor) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, materiais.getNome());
            ps.setInt(2, materiais.getQuantidade());
            ps.setString(3, materiais.getSetor());

            ps.executeUpdate();
            System.out.println("Mateirias salvo no banco");

        } catch (Exception e) {
            System.out.println("Erro ao salvar " + e.getMessage());

        }
    }
}