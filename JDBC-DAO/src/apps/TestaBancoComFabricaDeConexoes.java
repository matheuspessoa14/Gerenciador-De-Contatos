package apps;

import java.sql.Connection;
import java.sql.SQLException;

import banco.FabricaDeConexoes;

public class TestaBancoComFabricaDeConexoes {
	public static void main(String[] args) {
		try {
			Connection con = FabricaDeConexoes.getConnection();
			System.out.println("OK, Conectado ao banco MySQL local");
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
