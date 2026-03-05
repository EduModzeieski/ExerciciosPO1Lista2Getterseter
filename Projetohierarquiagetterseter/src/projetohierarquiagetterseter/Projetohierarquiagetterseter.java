
package projetohierarquiagetterseter;


public class Projetohierarquiagetterseter {

    public static void main(String[] args) {
        
        Carro carro = new Carro();

        carro.velocidadeMaxima = 220; // permitido pois está no mesmo pacote

        carro.exibirVelocidadeMaxima();
    }
}
    

