import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;


public class CrudProdutoGui extends JFrame {
    private ProdutoDAO produtoDAO;
    private JTextField nomeField, precoField;
    private JTable tabelaProdutos;
    private JButton adicionarBtn, listarBtn, atualizarBtn, excluirBtn;
    private int produtoIdSelecionando = -1;

    public CrudProdutoGui() {
        produtoDAO = new ProdutoDAO();

        setTitle("CRUD de Produtos");
        setLayout(new FlowLayout());
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //campos
        add(new JLabel("Nome: "));
        nomeField = new JTextField(20);
        add(nomeField);

        add(new JLabel("Preço: "));
        precoField = new JTextField(10);
        add(precoField);

        //Botões
        adicionarBtn = new JButton("Adicionar Produto");
        adicionarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = nomeField.getText();
                double preco = Double.parseDouble(precoField.getText());
                Produto produto = new Produto(0, nome, preco);
                produtoDAO.adicionarProduto(produto);
                JOptionPane.showMessageDialog(null, "Produto adicionado com sucesso!");
                limparCampos();
                listarProdutos();
            }
        });
        add(adicionarBtn);

        listarBtn = new JButton("Listar produtos");
        listarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            listarProdutos();
            }
        });
        add(listarBtn);

        atualizarBtn = new JButton("Atualizar Produto");
        atualizarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (produtoIdSelecionando == 1) {
                    JOptionPane.showMessageDialog(null, "Selecione um produto para atualizar");
                    return;
                }
                String nome = nomeField.getText();
                double preco = Double.parseDouble(precoField.getText());
                Produto produtoAtualizado = new Produto(produtoIdSelecionando, nome, preco);
                produtoDAO.atualizarProduto(produtoIdSelecionando, produtoAtualizado);
                JOptionPane.showMessageDialog(null, "Produto atualizado com sucesso");
                limparCampos();
                listarProdutos();
            }
        });
        add(atualizarBtn);

        excluirBtn = new JButton("Excluir Produto");
        excluirBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (produtoIdSelecionando == 1) {
                    JOptionPane.showMessageDialog(null, "Selecione um produto para excluir.");
                    return;
                }
                produtoDAO.excluirProduto(produtoIdSelecionando);
                JOptionPane.showMessageDialog(null, "Produto excluido com sucesso!");
                produtoIdSelecionando = -1;
                listarProdutos();
            }
        });
        add(excluirBtn);

        //tabela para exibir produtos
        tabelaProdutos = new JTable();
        JScrollPane scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setPreferredSize(new Dimension(550, 200));
        add(scrollPane);
    }

    private void listarProdutos() {
        List<Produto> produtos = produtoDAO.ListarProdutos();

        //Criando o modelo de tabela
        String[] colunas = {"ID", "Nome", "Preço"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0);

        for (Produto p : produtos) {
            modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getPreco()});
        }

        tabelaProdutos.setModel(modelo);

        //Adicionando um evento de seleção da linha
        tabelaProdutos.getSelectionModel().addListSelectionListener(e -> {
            int linhaSelecionada = tabelaProdutos.getSelectedRow();
        if (linhaSelecionada != -1) {
            produtoIdSelecionando = (int) tabelaProdutos.getValueAt(linhaSelecionada, 0);
            nomeField.setText(tabelaProdutos.getValueAt(linhaSelecionada, 1).toString());
            precoField.setText(tabelaProdutos.getValueAt(linhaSelecionada, 2).toString());
        }
        });
    }

    private void limparCampos() {
        nomeField.setText("");
        precoField.setText("");
    }

    public static void main(String[] args) {
        CrudProdutoGui gui = new CrudProdutoGui();
        gui.setVisible(true);
    }
}
