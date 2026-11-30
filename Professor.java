public class Professor extends Funcionario {
    private String departamento;

    public Professor(String nome, String cpf, String endereco, String codigo, double salario, String departamento) {
        super(nome, cpf, endereco, codigo, salario); // Chama o construtor de Funcionario
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}