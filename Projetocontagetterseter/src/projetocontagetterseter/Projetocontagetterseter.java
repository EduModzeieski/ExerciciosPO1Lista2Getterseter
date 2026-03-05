
package projetocontagetterseter;


public class Projetocontagetterseter {

   
    public static void main(String[] args) {
        
        Conta conta = new Conta();

        conta.titular = "Eduardo";

        conta.depositar(1000);
        conta.sacar(300);
        conta.sacar(800); 

        System.out.println("Titular: " + conta.titular);
        System.out.println("Saldo atual: R$ " + conta.getSaldo());
    }
        
        
        
}
    

