
package projetopessoagetterseter;


class Aluno extends Pessoa {

    // Método para definir a idade
    public void definirIdade(int idade) {
        this.idade = idade;
    }

    // Método para exibir a idade
    public void exibirIdade() {
        System.out.println("Idade do aluno: " + idade + " anos");
    }
}
