import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe responsável pela lógica de negócio e gerenciamento da lista de funcionários.
 * Atua como mediadora entre a interface de usuário e a persistência.
 */
public class GerenciadorFuncionarios {
    private ArrayList<Funcionario> funcionarios;
    private final FuncionarioRepository repository;
    private final AuditLogger logger;
    private final Random random = new Random();

    /**
     * Inicializa o gerenciador carregando os dados existentes do repositório.
     * @param repository Implementação do repositório para salvar/carregar dados.
     * @param logger Serviço de log para auditoria de ações.
     */
    public GerenciadorFuncionarios(FuncionarioRepository repository, AuditLogger logger) {
        this.repository = repository;
        this.logger = logger;
        this.funcionarios = repository.carregarTodos();
    }

    /**
     * Adiciona um novo funcionário ao sistema.
     * Valida se a matrícula já existe antes de cadastrar.
     * @param novoFuncionario Objeto funcionário a ser adicionado.
     * @throws MatriculaDuplicadaException Se a matrícula já estiver em uso.
     */
    public void adicionarFuncionario(Funcionario novoFuncionario) {
        if (buscarPorMatricula(novoFuncionario.matricula) != null) {
            throw new MatriculaDuplicadaException(novoFuncionario.matricula);
        }
        funcionarios.add(novoFuncionario);
        repository.salvarTodos(funcionarios);
        logger.log("Cadastrado: " + novoFuncionario.nome + " (Mat: " + novoFuncionario.matricula + ")");
    }

    /**
     * Remove um funcionário do sistema baseado na sua matrícula.
     * @param matricula A matrícula do funcionário a ser removido.
     * @return true se a remoção foi bem sucedida.
     * @throws FuncionarioNaoEncontradoException Se a matrícula não existir.
     */
    public boolean removerFuncionario(String matricula) {
        Funcionario f = buscarPorMatricula(matricula);
        if (f == null) throw new FuncionarioNaoEncontradoException(matricula);
        
        funcionarios.remove(f);
        repository.salvarTodos(funcionarios);
        logger.log("Removido: " + f.nome + " (Mat: " + matricula + ")");
        return true;
    }

    /**
     * Busca funcionários cujo nome contenha o termo pesquisado.
     * @param nome Termo de busca (insensível a maiúsculas/minúsculas).
     * @return Lista de funcionários encontrados.
     * @throws FuncionarioNaoEncontradoException Se nenhum resultado for encontrado.
     */
    public ArrayList<Funcionario> buscarPorNome(String nome) {
        ArrayList<Funcionario> encontrados = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            if (f.nome.toLowerCase().contains(nome.toLowerCase())) {
                encontrados.add(f);
            }
        }
        if (encontrados.isEmpty()) throw new FuncionarioNaoEncontradoException(nome);
        return encontrados;
    }

    /**
     * Gera um arquivo de texto (.txt) contendo o recibo de pagamento (holerite).
     * @param matricula Matrícula do funcionário.
     * @throws FuncionarioNaoEncontradoException Se o funcionário não existir.
     * @throws PayrollException Se houver erro na escrita do arquivo.
     */
    public void gerarHolerite(String matricula) {
        Funcionario f = buscarPorMatricula(matricula);
        if (f == null) throw new FuncionarioNaoEncontradoException(matricula);

        String fileName = "holerite_" + f.matricula + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("====================================================");
            writer.println("             RECIBO DE PAGAMENTO (HOLERITE)         ");
            writer.println("====================================================");
            writer.println(" Nome: " + f.nome);
            writer.println(" Matrícula: " + f.matricula);
            writer.println("----------------------------------------------------");
            writer.printf(" Salário Bruto:               R$ %,20.2f\n", f.calcularSalario());
            writer.printf(" Desconto INSS (11%%):         R$ %,20.2f\n", f.calcularDesconto());
            writer.println("----------------------------------------------------");
            writer.printf(" SALÁRIO LÍQUIDO:             R$ %,20.2f\n", f.calcularSalarioLiquido());
            writer.println("====================================================");
            writer.println(" Data de emissão: " + java.time.LocalDate.now());
            
            logger.log("Holerite gerado para: " + f.nome + " (Arquivo: " + fileName + ")");
        } catch (IOException e) {
            throw new PayrollException("Erro ao gerar arquivo de holerite: " + e.getMessage());
        }
    }

    /**
     * Retorna uma lista de funcionários filtrada por uma classe específica.
     * @param tipo A classe do tipo de funcionário desejado (ex: FuncionarioPadrao.class).
     * @return Lista de funcionários do tipo especificado, ordenada por nome.
     */
    public ArrayList<Funcionario> getFuncionariosPorTipo(Class<?> tipo) {
        ArrayList<Funcionario> filtrados = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            if (tipo.isInstance(f)) {
                filtrados.add(f);
            }
        }
        filtrados.sort((f1, f2) -> f1.nome.compareToIgnoreCase(f2.nome));
        return filtrados;
    }

    /**
     * Busca um funcionário específico pela sua matrícula.
     * @param matricula Matrícula a ser pesquisada.
     * @return O objeto Funcionario encontrado, ou null se não existir.
     */
    public Funcionario buscarPorMatricula(String matricula) {
        return funcionarios.stream()
                .filter(f -> f.matricula.equals(matricula))
                .findFirst()
                .orElse(null);
    }

    /**
     * Gera um número de matrícula aleatório de 4 dígitos que não exista no sistema.
     * @return Uma string de 4 dígitos representando a nova matrícula.
     */
    public String gerarMatriculaUnica() {
        String novaMatricula;
        do {
            novaMatricula = String.valueOf(1000 + random.nextInt(9000));
        } while (buscarPorMatricula(novaMatricula) != null);
        return novaMatricula;
    }

    /**
     * Retorna a lista completa de funcionários ordenada por nome.
     * @return Cópia da lista de funcionários para proteger o estado interno.
     */
    public ArrayList<Funcionario> getListaFuncionarios() {
        ArrayList<Funcionario> lista = new ArrayList<>(funcionarios);
        lista.sort((f1, f2) -> f1.nome.compareToIgnoreCase(f2.nome));
        return lista;
    }

    /**
     * Calcula a soma total de todos os salários brutos da empresa.
     * @return Valor total da folha bruta.
     */
    public double calcularTotalFolha() {
        return funcionarios.stream().mapToDouble(Funcionario::calcularSalario).sum();
    }

    /**
     * Calcula a média dos salários brutos da empresa.
     * @return Valor médio salarial.
     */
    public double calcularMediaSalarial() {
        if (funcionarios.isEmpty()) return 0;
        return calcularTotalFolha() / funcionarios.size();
    }

    /**
     * Localiza o funcionário que possui o maior salário bruto atual.
     * @return O objeto Funcionario com maior salário, ou null se a lista estiver vazia.
     */
    public Funcionario getMaiorSalario() {
        return funcionarios.stream()
                .max((f1, f2) -> Double.compare(f1.calcularSalario(), f2.calcularSalario()))
                .orElse(null);
    }

    /**
     * Retorna a quantidade total de funcionários cadastrados.
     * @return Total de colaboradores.
     */
    public int totalFuncionarios() {
        return funcionarios.size();
    }
}
