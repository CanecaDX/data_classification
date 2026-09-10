package supermercado;

public class Produto {
    private Descricao descricao;
    private Double preco;
    private int quantidadeEstoque;

    public Produto(Descricao descricao, Double preco, int quantidadeEstoque) {
        this.descricao = descricao;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Descricao getDescricao(){ 
        return descricao; 
    }

    public Double getPreco(){ 
        return preco; 
    }
    public int getQuantidadeEstoque(){
        return quantidadeEstoque; 
    }

    public boolean baixarEstoque(int quantidade){
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            return true;
        }
        return false;
    }
}
