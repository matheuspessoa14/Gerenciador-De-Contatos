package javadb;

import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcTeste {
	public static void main(String[] args) {
		String stringDeConexao = "jdbc:mysql://localhost:3306/test";
		String user = "root";
		String passwd = "";
		
		try {
			DriverManager.getConnection(stringDeConexao, user, passwd);
			System.out.println("Conexão com o Banco de Dados realizada com sucesso!!!");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
