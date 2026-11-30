public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Maria Silva", "111.222.333-44", "Rua A, 123", "2026001");
        
        Professor prof = new Professor(
            "Carlos Souza", "555.666.777-88", "Av. B, 456", 
            "FUNC-10", 5500.00, "Ciência da Computação"
        );
        
        Coordenador coord = new Coordenador(
            "Ana Lima", "999.888.777-66", "Rua C, 789", 
            "FUNC-02", 7200.00, "Engenharia de Software"
        );

        System.out.println("=== DADOS DO ALUNO ===");
        System.out.println("Nome: " + aluno.getNome() + " | Matrícula: " + aluno.getMatricula());

        System.out.println("\n=== DADOS DO PROFESSOR ===");
        System.out.println("Nome: " + prof.getNome() + " | Código: " + prof.getCodigo() + " | Depto: " + prof.getDepartamento());

        System.out.println("\n=== DADOS DO COORDENADOR ===");
        System.out.println("Nome: " + coord.getNome() + " | Salário: R$ " + coord.getSalario() + " | Curso: " + coord.getCurso());
    }
}