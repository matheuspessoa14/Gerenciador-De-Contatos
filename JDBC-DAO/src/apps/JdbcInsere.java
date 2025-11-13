package apps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import banco.FabricaDeConexoes;

public class JdbcInsere {
	public static void main(String[] args) {
		try {
			Connection con = FabricaDeConexoes.getConnection();
			String insrt = "insert into contatos2 (nome,email,endereco) values (?,?,?)";
			PreparedStatement stmt = con.prepareStatement(insrt);
			stmt.setString(1, "Matheus");
			stmt.setString(2, "matheus@matheus.com");
			stmt.setString(3, "Av. Brasil, 1000");
			stmt.execute(); // joga as informações no banco de dados
			stmt.close();
			con.close();
			System.out.println("Gravação feita com sucesso");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
