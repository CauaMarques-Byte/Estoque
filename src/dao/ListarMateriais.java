package dao;

import Config.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ListarMateriais {
    public void listar(){
        String sql = "SELECT * FROM materiais";

        try(Connection connection = DataBaseConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("nome") + " | " +
                                rs.getInt("quantidade") + " | " +
                                rs.getString("setor")
                );
            }

        }catch(Exception e){
            System.out.println("Erro ao listar " + e.getMessage());
        }
    }
}
