package Config;
import Config.DataBaseConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args){
        try{
            Connection connection = DataBaseConnection.getConnection();
            System.out.println("Conectado com sucesso");
        } catch (Exception e){
            System.out.println("Erro ao conectar " + e.getMessage());
        }
    }
}
