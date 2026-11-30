public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Giankarlo Rocha Freire Fernandes de Oliveira", "222.222.222-22", "Rua das Amapolas, 563", "20261198060001");
        
        Professor prof = new Professor(
            "Tatiana Amaral Sorrentino", "555.999.999-99", "Av. sei lá, sn", 
            "FUNC-10", 5500.00, "Tecnologia em Sistemas para Internet"
        );
        
        Coordenador coord = new Coordenador(
            "Bruno Gomes de Araújo", "999.888.000-00", "Natal, sn", 
            "FUNC-02", 16000.00, "Tecnologia em Sistemas para Internet"
        );

        System.out.println("=== DADOS DO ALUNO ===");
        System.out.println("Nome: " + aluno.getNome() + " | Matrícula: " + aluno.getMatricula());

        System.out.println("\n=== DADOS DO PROFESSOR ===");
        System.out.println("Nome: " + prof.getNome() + " | Código: " + prof.getCodigo() + " | Depto: " + prof.getDepartamento());

        System.out.println("\n=== DADOS DO COORDENADOR ===");
        System.out.println("Nome: " + coord.getNome() + " | Salário: R$ " + coord.getSalario() + " | Curso: " + coord.getCurso());
    }
}