package projetocarrogetterseter;


public class Projetocarrogetterseter {

    
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.setMarca("Toyota");
        carro.setModelo("Corolla");

        carro.setAno(1800);  
        carro.setAno(2022);  

        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Ano: " + carro.getAno());
    }
    
}
