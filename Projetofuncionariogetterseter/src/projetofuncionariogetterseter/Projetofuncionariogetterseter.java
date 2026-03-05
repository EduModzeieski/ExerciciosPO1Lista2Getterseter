
package projetofuncionariogetterseter;


public class Projetofuncionariogetterseter {


    public static void main(String[] args) {
        
        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Carlos");
        funcionario.setSalario(3500.00);

        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Salário: R$ " + funcionario.getSalario());
    }
        
        
}
    

