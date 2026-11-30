public class Coordenador extends Funcionario {
    private String curso;

    public Coordenador(String nome, String cpf, String endereco, String codigo, double salario, String curso) {
        super(nome, cpf, endereco, codigo, salario); // Chama o construtor de Funcionario
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}