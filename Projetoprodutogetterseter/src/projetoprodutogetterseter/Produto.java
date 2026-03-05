
package projetoprodutogetterseter;


public class Produto {
    private String nome;
    private double preco;
    
     public String getNome(){
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido!");
        }
   }

    public double getPreco() {
        return preco;
    }


}