package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import banco.FabricaDeConexoes;
import model.Contatos2;

public class Contatos2Dao {

    private Connection con;

    public Contatos2Dao() throws SQLException {
        this.con = FabricaDeConexoes.getConnection();
    }
    
    // cadastrar | adicionar contato

    public void adicionaContato2(Contatos2 contato2) throws SQLException {
        String insrt = "insert into contatos (nome,email,endereco) values (?,?,?)";
        PreparedStatement stmt = con.prepareStatement(insrt);
        stmt.setString(1, contato2.getNome());
        stmt.setString(2, contato2.getEmail());
        stmt.setString(3, contato2.getEndereco());
        stmt.execute();
        stmt.close();
        con.close();
    }
    
    // listar os contatos cadastrados

    public List<Contatos2> getLista() throws SQLException {
        String query = "select * from contatos";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rset = stmt.executeQuery();

        List<Contatos2> contatos = new ArrayList<Contatos2>();

        while (rset.next()) {
            Contatos2 contato2 = new Contatos2();
            contato2.setNome(rset.getString("nome"));
            contato2.setEmail(rset.getString("email"));
            contato2.setEndereco(rset.getString("endereco"));
            contatos.add(contato2);
        }

        rset.close();
        stmt.close();
        con.close();

        return contatos;
    }

    // buscar por letra 
    
    public List<Contatos2> buscarPorLetra(String letra) throws SQLException {
        String query = "select * from contatos where nome like ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, letra + "%");

        ResultSet rset = stmt.executeQuery();
        List<Contatos2> lista = new ArrayList<Contatos2>();

        while (rset.next()) {
            Contatos2 c = new Contatos2();
            c.setNome(rset.getString("nome"));
            c.setEmail(rset.getString("email"));
            c.setEndereco(rset.getString("endereco"));
            lista.add(c);
        }

        rset.close();
        stmt.close();
        con.close();

        return lista;
    }

    // pesquisar por ID
    
    public Contatos2 pesquisar(int id) throws SQLException {
        String query = "select * from contatos where id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, id);

        ResultSet rset = stmt.executeQuery();

        Contatos2 c = null;

        if (rset.next()) {
            c = new Contatos2();
            c.setNome(rset.getString("nome"));
            c.setEmail(rset.getString("email"));
            c.setEndereco(rset.getString("endereco"));
        }

        rset.close();
        stmt.close();
        con.close();

        return c;
    }

    // alterar contato
    
    public void alterar(Contatos2 contato, int id) throws SQLException {
        String query = "update contatos set nome=?, email=?, endereco=? where id=?";

        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, contato.getNome());
        stmt.setString(2, contato.getEmail());
        stmt.setString(3, contato.getEndereco());
        stmt.setInt(4, id);

        stmt.executeUpdate();
        stmt.close();
        con.close();
    }

    // remover contato
    
    public void remove(int id) throws SQLException {
        String query = "delete from contatos where id=?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, id);

        stmt.executeUpdate();
        stmt.close();
        con.close();
    }
}
