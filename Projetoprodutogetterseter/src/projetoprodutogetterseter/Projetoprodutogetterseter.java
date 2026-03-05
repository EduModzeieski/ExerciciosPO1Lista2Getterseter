
package projetoprodutogetterseter;


public class Projetoprodutogetterseter {

    
    public static void main(String[] args) {
            
        Produto P1 = new Produto();
        P1.setNome("Coca-Cola 600ml");
        P1.setPreco(-10);
        
        
        System.out.println("Produto: " + P1.getNome() + "\n" + "Preço do produto: " + P1.getPreco());
        
        
    }
}
