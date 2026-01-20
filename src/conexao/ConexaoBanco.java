package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    public static Connection getConexao(){
        String local = "jdbc:mysql://127.0.0.1:3306/Morauni";
        String usuario = "root";
        String senha = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(local, usuario, senha);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL não encontrado!");
            return null;
        } catch (SQLException e) {
            System.out.println("Erro para conectar com o banco!");
            return null;
        }



    }
}
