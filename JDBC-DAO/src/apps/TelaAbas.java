package apps;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

import dao.Contatos2Dao;
import model.Contatos2;

public class TelaAbas extends JFrame {
	
	// tela inicial
	
    public TelaAbas() {
        setTitle("Gerenciador de Contatos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();

        abas.add("Cadastrar", painelCadastrar());
        abas.add("Listar", painelListar());
        abas.add("Buscar por Letra", painelBuscarLetra());
        abas.add("Pesquisar ID", painelPesquisarID());
        abas.add("Alterar", painelAlterar());
        abas.add("Remover", painelRemover());

        add(abas);
    }

    // Aba Cadastrar

    private JPanel painelCadastrar() {
        JPanel p = new JPanel(new GridLayout(5, 2, 5, 5));

        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField endereco = new JTextField();
        JButton btn = new JButton("Salvar");

        p.add(new JLabel("Nome:"));
        p.add(nome);
        p.add(new JLabel("Email:"));
        p.add(email);
        p.add(new JLabel("Endereço:"));
        p.add(endereco);
        p.add(new JLabel());
        p.add(btn);

        btn.addActionListener(e -> {
            try {
                if (nome.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nome é obrigatório.");
                    return;
                }

                Contatos2 c = new Contatos2();
                c.setNome(nome.getText());
                c.setEmail(email.getText());
                c.setEndereco(endereco.getText());

                new Contatos2Dao().adicionaContato2(c);
                JOptionPane.showMessageDialog(null, "Contato salvo!");

                nome.setText("");
                email.setText("");
                endereco.setText("");

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        return p;
    }
    
    // Aba de Listar 
    
    private JPanel painelListar() {
        JPanel p = new JPanel(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btn = new JButton("Atualizar");

        p.add(new JScrollPane(area), BorderLayout.CENTER);
        p.add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> {
            try {
                List<Contatos2> lista = new Contatos2Dao().getLista();
                area.setText("");

                for (Contatos2 c : lista) {
                    area.append(
                        "Nome: " + c.getNome() +
                        " | Email: " + c.getEmail() +
                        " | Endereço: " + c.getEndereco() + "\n"
                    );
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        return p;
    }
    
	 // Aba de Busca por Letra

    private JPanel painelBuscarLetra() {
        JPanel p = new JPanel(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1, 2, 5, 5));
        JTextField letra = new JTextField();
        JButton btn = new JButton("Buscar");

        top.add(new JLabel("Letra inicial:"));
        top.add(letra);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(area), BorderLayout.CENTER);
        p.add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> {
            try {
                if (letra.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Digite uma letra.");
                    return;
                }

                List<Contatos2> lista = new Contatos2Dao().buscarPorLetra(letra.getText());
                area.setText("");

                for (Contatos2 c : lista) {
                    area.append(c.getNome() + " | " + c.getEmail() + "\n");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        return p;
    }
    
    // Aba de Pesquisa por ID

    private JPanel painelPesquisarID() {
        JPanel p = new JPanel(new GridLayout(5, 2, 5, 5));

        JTextField id = new JTextField();
        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField endereco = new JTextField();
        JButton btn = new JButton("Pesquisar");

        nome.setEditable(false);
        email.setEditable(false);
        endereco.setEditable(false);

        p.add(new JLabel("ID:"));
        p.add(id);
        p.add(new JLabel());
        p.add(btn);
        p.add(new JLabel("Nome:"));
        p.add(nome);
        p.add(new JLabel("Email:"));
        p.add(email);
        p.add(new JLabel("Endereço:"));
        p.add(endereco);

        btn.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(id.getText());
                Contatos2 c = new Contatos2Dao().pesquisar(cid);

                if (c != null) {
                    nome.setText(c.getNome());
                    email.setText(c.getEmail());
                    endereco.setText(c.getEndereco());
                } else {
                    JOptionPane.showMessageDialog(null, "ID não encontrado.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "ID inválido.");
            }
        });

        return p;
    }
    
    // Aba de Alterar Cadastro

    private JPanel painelAlterar() {

        JPanel p = new JPanel(new GridLayout(6, 2, 5, 5));

        JTextField id = new JTextField();
        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField endereco = new JTextField();

        JButton btnCarregar = new JButton("Carregar Dados");
        JButton btnConfirmar = new JButton("Confirmar Alteração");

        // Desabilitado até confirmar o ID
        
        nome.setEditable(false);
        email.setEditable(false);
        endereco.setEditable(false);
        btnConfirmar.setEnabled(false);

        p.add(new JLabel("ID: "));
        p.add(id);
        p.add(new JLabel(""));
        p.add(btnCarregar);

        p.add(new JLabel("Nome atual: "));
        p.add(nome);

        p.add(new JLabel("Email atual: "));
        p.add(email);

        p.add(new JLabel("Endereço atual: "));
        p.add(endereco);

        p.add(new JLabel(""));
        p.add(btnConfirmar);

        // Confirmar os dados 
        
        btnCarregar.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(id.getText());

                Contatos2Dao dao = new Contatos2Dao();
                Contatos2 c = dao.pesquisar(cid);

                if (c != null) {
                    nome.setText(c.getNome());
                    email.setText(c.getEmail());
                    endereco.setText(c.getEndereco());

                    nome.setEditable(true);
                    email.setEditable(true);
                    endereco.setEditable(true);
                    btnConfirmar.setEnabled(true);

                } else {
                    JOptionPane.showMessageDialog(null, "ID não encontrado.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "ID inválido.");
            }
        });

        // Confirmar Alteração feita!
        
        btnConfirmar.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(id.getText());

                Contatos2 c = new Contatos2();
                c.setNome(nome.getText());
                c.setEmail(email.getText());
                c.setEndereco(endereco.getText());

                new Contatos2Dao().alterar(c, cid);
                JOptionPane.showMessageDialog(null, "Contato alterado com sucesso!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao alterar.");
            }
        });

        return p;
    }
    
    // Aba de remover cadastro
    
    private JPanel painelRemover() {

        JPanel p = new JPanel(new GridLayout(6, 2, 5, 5));

        JTextField id = new JTextField();
        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField endereco = new JTextField();

        JButton btnCarregar = new JButton("Carregar");
        JButton btnRemover = new JButton("Confirmar Remoção");

        // desabilitado até carregar
        
        nome.setEditable(false);
        email.setEditable(false);
        endereco.setEditable(false);
        btnRemover.setEnabled(false);

        p.add(new JLabel("ID:"));
        p.add(id);
        p.add(new JLabel(""));
        p.add(btnCarregar);

        p.add(new JLabel("Nome:"));
        p.add(nome);

        p.add(new JLabel("Email:"));
        p.add(email);

        p.add(new JLabel("Endereço:"));
        p.add(endereco);

        p.add(new JLabel(""));
        p.add(btnRemover);

        // carregar informações do cadastro 
        
        btnCarregar.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(id.getText());
                Contatos2Dao dao = new Contatos2Dao();
                Contatos2 c = dao.pesquisar(cid);

                if (c != null) {
                    nome.setText(c.getNome());
                    email.setText(c.getEmail());
                    endereco.setText(c.getEndereco());

                    btnRemover.setEnabled(true);

                } else {
                    JOptionPane.showMessageDialog(null, "ID não encontrado.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "ID inválido.");
            }
        });

        // confirmar a remoção do cadastro
        
        btnRemover.addActionListener(e -> {
            int resp = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja remover este contato?",
                    "Confirmar Remoção",
                    JOptionPane.YES_NO_OPTION
            );

            if (resp == JOptionPane.YES_OPTION) {
                try {
                    new Contatos2Dao().remove(Integer.parseInt(id.getText()));
                    JOptionPane.showMessageDialog(null, "Contato removido!");

                    nome.setText("");
                    email.setText("");
                    endereco.setText("");
                    btnRemover.setEnabled(false);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao remover.");
                }
            }
        });

        return p;
    }


    // main padrão

    public static void main(String[] args) {
        new TelaAbas().setVisible(true);
    }
}

