package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {
	
	private static String url = "jdbc:sqlite:clientes.db";
	
	public static Connection conectar() {
		Connection conexao = null;
		try {
			conexao = DriverManager.getConnection(url);
		}catch(SQLException e) {
			JOptionPane.showMessageDialog(
				    null,
				    "Não foi possível conectar ao banco de dados.",
				    "Erro de conexão",
				    JOptionPane.ERROR_MESSAGE
				);
		}
		return conexao;				
	}

}
