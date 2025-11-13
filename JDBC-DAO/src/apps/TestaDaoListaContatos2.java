package apps;

import java.sql.SQLException;
import java.util.List;

import dao.Contatos2Dao;
import model.Contatos2;

public class TestaDaoListaContatos2 {
	public static void main(String[] args) {
		try {
			Contatos2Dao cdao = new Contatos2Dao();
			List<Contatos2> contatos2 = cdao.getLista();
			
			for (Contatos2 contato : contatos2) {
				System.out.println("====================================");
				System.out.println("Nome do contato: "+contato.getNome());
				System.out.println("E-mail do contato: "+contato.getEmail());
				System.out.println("Endereço do contato: "+contato.getEndereco());
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
