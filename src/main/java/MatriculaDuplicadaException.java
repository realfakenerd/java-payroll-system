public class MatriculaDuplicadaException extends PayrollException {
    public MatriculaDuplicadaException(String matricula) {
        super("Erro: A matrícula " + matricula + " já está cadastrada no sistema.");
    }
}
