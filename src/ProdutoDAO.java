import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private List<Produto> produtos = new ArrayList<>();
    private int contador = 1;

    //Método para adicionar um produto:
    public void adicionarProduto(Produto produto) {
        produto.setId(contador++);
        produtos.add(produto);
    }
    //Método para listar todos os produtos:
    public List<Produto> ListarProdutos() {
        return produtos;
    }
    //Método para atualizar o produto:
    public void atualizarProduto(int id, Produto produtoAtualizado) {
        for ( Produto p: produtos ){
            if (p.getId() == id){
                p.setNome(produtoAtualizado.getNome());
                p.setPreco(produtoAtualizado.getPreco());
                break;
            }
        }
    }
    //Método para excluir um produto:
    public void excluirProduto(int id){
        produtos.removeIf( p -> p.getId() == id);
    }
}
