public class FuncionarioNaoEncontradoException extends PayrollException {
    public FuncionarioNaoEncontradoException(String termo) {
        super("Erro: Nenhum funcionário encontrado para o termo '" + termo + "'.");
    }
}
