import java.util.ArrayList;

/**
 * Interface que define o contrato para persistência de dados de funcionários.
 */
public interface FuncionarioRepository {
    /**
     * Salva a lista completa de funcionários no meio de armazenamento.
     * @param funcionarios Lista de funcionários a ser persistida.
     */
    void salvarTodos(ArrayList<Funcionario> funcionarios);

    /**
     * Carrega todos os funcionários do meio de armazenamento.
     * @return Lista de funcionários carregada.
     */
    ArrayList<Funcionario> carregarTodos();
}
