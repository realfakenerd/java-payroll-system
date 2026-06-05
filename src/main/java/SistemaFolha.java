/**
 * Classe principal que orquestra a inicialização do sistema.
 * Aplica os princípios SOLID para montagem das dependências.
 */
public class SistemaFolha {
    /**
     * Ponto de entrada da aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        // Orquestração das camadas seguindo SOLID
        FuncionarioRepository repository = new CsvFuncionarioRepository();
        AuditLogger logger = new AuditLogger();
        GerenciadorFuncionarios gerenciador = new GerenciadorFuncionarios(repository, logger);
        ConsoleUI ui = new ConsoleUI(gerenciador);
        
        // Início da aplicação
        ui.iniciar();
    }
}
