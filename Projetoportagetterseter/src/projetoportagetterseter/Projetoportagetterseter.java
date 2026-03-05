
package projetoportagetterseter;


public class Projetoportagetterseter {

    
    public static void main(String[] args) {
        
         Porta porta = new Porta();

        porta.abrir();
        porta.abrir();   

        porta.fechar();
        porta.fechar();  

        System.out.println("Estado final da porta: " + 
            (porta.estaAberta() ? "Aberta" : "Fechada"));
    }
        
        
        
}

