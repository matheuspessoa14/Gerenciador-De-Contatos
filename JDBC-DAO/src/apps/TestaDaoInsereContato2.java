package apps;

import java.sql.SQLException;

import dao.Contatos2Dao;
import model.Contatos2;

public class TestaDaoInsereContato2 {
	public static void main(String[] args) {
		Contatos2 contato2 = new Contatos2();
		contato2.setNome("Lara");
		contato2.setEmail("lara@lara.com");
		contato2.setEndereco("Av. Brasil, 1001");
		
		Contatos2Dao dao;
		
		try {
			dao = new Contatos2Dao();
			dao.adicionaContato2(contato2);
			System.out.println("Gravação feita com sucesso!");
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
}