public class Produto {

    private double preco;
    private  int cod;
    private String nome;
    private int estoque;

    public Produto(double preco, int cod, String nome, int estoque) {
        this.preco = preco;
        this.cod = cod;
        this.nome = nome;
        this.estoque = estoque;
    }

    public double getPreco() {
        return preco;
    }

    public int getCod() {
        return cod;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }
   //setter apenas para preço


    public void setPreco(double preco) {
        if(preco>=0){
            this.preco = preco;

        }

    }

    void ExibirInfo(){
        System.out.println("Nome:" + nome);
        System.out.println("Código do produto:" + cod);
        System.out.printf("Preço: %.2f%n",preco);
        System.out.println("Estoque:" + estoque);

    }

}
