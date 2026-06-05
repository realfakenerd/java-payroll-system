import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * Interface de usuário via terminal (Console).
 * Responsável pela interação direta com o usuário, validação de inputs e exibição de dados.
 */
public class ConsoleUI {
    private final Scanner scanner;
    private final GerenciadorFuncionarios gerenciador;
    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    // Cores ANSI
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String BLUE = "\u001B[34m";

    /**
     * Inicializa a interface com o gerenciador de funcionários.
     * @param gerenciador Instância do gerenciador para operações de dados.
     */
    public ConsoleUI(GerenciadorFuncionarios gerenciador) {
        this.scanner = new Scanner(System.in);
        this.gerenciador = gerenciador;
    }

    /**
     * Inicia o loop principal do menu do sistema.
     */
    public void iniciar() {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
            if (opcao != 0) pausar();
        }
        scanner.close();
    }

    private void exibirMenu() {
        limparTela();
        System.out.println(CYAN + "===============================================" + RESET);
        System.out.println(CYAN + "       SISTEMA DE FOLHA DE PAGAMENTOS          " + RESET);
        System.out.println(CYAN + "===============================================" + RESET);
        System.out.println(" 1. Cadastrar Funcionário Padrão");
        System.out.println(" 2. Cadastrar Funcionário Comissionado");
        System.out.println(" 3. Cadastrar Funcionário Produção");
        System.out.println(" 4. " + BLUE + "Gerar Folha de Pagamento" + RESET);
        System.out.println(" 5. " + BLUE + "Ver Estatísticas da Folha" + RESET);
        System.out.println(" 6. " + YELLOW + "Gerenciar (Buscar/Remover/Filtrar)" + RESET);
        System.out.println(" 0. " + RED + "Sair" + RESET);
        System.out.println(CYAN + "-----------------------------------------------" + RESET);
        System.out.print(" Escolha uma opção: ");
    }

    private int lerOpcao() {
        try {
            String entrada = scanner.nextLine();
            if (entrada.isEmpty()) return -1;
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Processa a opção escolhida pelo usuário chamando o método correspondente.
     * @param opcao Código da opção do menu.
     */
    private void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1 -> cadastrarPadrao();
                case 2 -> cadastrarComissionado();
                case 3 -> cadastrarProducao();
                case 4 -> exibirFolha();
                case 5 -> exibirEstatisticas();
                case 6 -> menuGerenciamento();
                case 0 -> System.out.println(YELLOW + "\n Finalizando sistema..." + RESET);
                case -1 -> System.out.println(RED + "\n [!] Erro: Opção inválida. Digite um número." + RESET);
                default -> System.out.println(RED + "\n [!] Opção inválida." + RESET);
            }
        } catch (PayrollException e) {
            System.out.println(RED + "\n [!] " + e.getMessage() + RESET);
        } catch (Exception e) {
            System.out.println(RED + "\n [!] Erro inesperado: " + e.getMessage() + RESET);
        }
    }

    private void cadastrarPadrao() {
        System.out.println(CYAN + "\n--- CADASTRO: FUNCIONÁRIO PADRÃO ---" + RESET);
        String nome = lerString(" Nome: ");
        String mat = lerMatricula();
        gerenciador.adicionarFuncionario(new FuncionarioPadrao(nome, mat));
        System.out.println(GREEN + "\n [+] Funcionário cadastrado com sucesso!" + RESET);
    }

    private void cadastrarComissionado() {
        System.out.println(CYAN + "\n--- CADASTRO: FUNCIONÁRIO COMISSIONADO ---" + RESET);
        String nome = lerString(" Nome: ");
        String mat = lerMatricula();
        double vendas = lerDouble(" Valor das vendas: ");
        double comissao = lerDouble(" % de comissão: ");
        gerenciador.adicionarFuncionario(new FuncionarioComissionado(nome, mat, vendas, comissao));
        System.out.println(GREEN + "\n [+] Funcionário cadastrado com sucesso!" + RESET);
    }

    private void cadastrarProducao() {
        System.out.println(CYAN + "\n--- CADASTRO: FUNCIONÁRIO PRODUÇÃO ---" + RESET);
        String nome = lerString(" Nome: ");
        String mat = lerMatricula();
        int qtd = lerInt(" Qtd de peças: ");
        double valor = lerDouble(" Valor por peça: ");
        gerenciador.adicionarFuncionario(new FuncionarioProducao(nome, mat, qtd, valor));
        System.out.println(GREEN + "\n [+] Funcionário cadastrado com sucesso!" + RESET);
    }

    private void exibirFolha() {
        ArrayList<Funcionario> lista = gerenciador.getListaFuncionarios();
        exibirTabela(lista, "FOLHA DE PAGAMENTO COMPLETA");
    }

    private void exibirTabela(ArrayList<Funcionario> lista, String titulo) {
        if (lista.isEmpty()) {
            System.out.println(YELLOW + "\n [!] Nenhum funcionário nesta categoria." + RESET);
            return;
        }
        System.out.println(CYAN + "\n               --- " + titulo + " ---" + RESET);
        System.out.printf(BLUE + " | %-20s | %-10s | %-15s | %-12s | %-15s |\n" + RESET, 
            "Nome", "Matrícula", "Salário Bruto", "Desc. INSS", "Salário Líquido");
        System.out.println(" |----------------------|------------|-----------------|--------------|-----------------|");
        for (Funcionario f : lista) {
            System.out.printf(" | %-20s | %-10s | %-15s | %-12s | " + GREEN + "%-15s" + RESET + " |\n", 
                f.nome, f.matricula, 
                moeda.format(f.calcularSalario()), 
                moeda.format(f.calcularDesconto()),
                moeda.format(f.calcularSalarioLiquido()));
        }
    }

    private void exibirEstatisticas() {
        if (gerenciador.totalFuncionarios() == 0) {
            System.out.println(YELLOW + "\n [!] Não há dados para estatísticas." + RESET);
            return;
        }
        System.out.println(CYAN + "\n--- ESTATÍSTICAS DA EMPRESA ---" + RESET);
        System.out.printf(" Total de Colaboradores: %d\n", gerenciador.totalFuncionarios());
        System.out.printf(" Custo Total (Líquido):  " + GREEN + "%s\n" + RESET, 
            moeda.format(gerenciador.getListaFuncionarios().stream().mapToDouble(Funcionario::calcularSalarioLiquido).sum()));
        System.out.printf(" Média Salarial (Bruta): %s\n", moeda.format(gerenciador.calcularMediaSalarial()));
        Funcionario top = gerenciador.getMaiorSalario();
        System.out.printf(" Maior Salário Atual:    " + GREEN + "%s" + RESET + " (%s)\n", 
            moeda.format(top.calcularSalario()), top.nome);
    }

    private void menuGerenciamento() {
        System.out.println(CYAN + "\n--- GERENCIAMENTO ---" + RESET);
        System.out.println(" 1. Buscar por Matrícula");
        System.out.println(" 2. Buscar por Nome (RH)");
        System.out.println(" 3. Remover por Matrícula");
        System.out.println(" 4. Filtrar por Categoria");
        System.out.println(" 5. Gerar Holerite (.txt)");
        int sub = lerInt("\n Escolha: ");

        switch (sub) {
            case 1 -> {
                String mat = lerString(" Matrícula: ");
                Funcionario f = gerenciador.buscarPorMatricula(mat);
                if (f != null) {
                    System.out.println(GREEN + "\n [v] Encontrado:" + RESET);
                    System.out.println(" " + f.toString().replace("\n", "\n "));
                } else {
                    System.out.println(RED + "\n [x] Matrícula não encontrada." + RESET);
                }
            }
            case 2 -> {
                String nome = lerString(" Nome ou parte do nome: ");
                ArrayList<Funcionario> encontrados = gerenciador.buscarPorNome(nome);
                exibirTabela(encontrados, "RESULTADO DA BUSCA POR NOME");
            }
            case 3 -> {
                String mat = lerString(" Matrícula: ");
                gerenciador.removerFuncionario(mat);
                System.out.println(GREEN + "\n [v] Removido com sucesso!" + RESET);
            }
            case 4 -> {
                System.out.println("\n 1. Padrão | 2. Comissionado | 3. Produção");
                int tipo = lerInt(" Categoria: ");
                ArrayList<Funcionario> filtrados = switch (tipo) {
                    case 1 -> gerenciador.getFuncionariosPorTipo(FuncionarioPadrao.class);
                    case 2 -> gerenciador.getFuncionariosPorTipo(FuncionarioComissionado.class);
                    case 3 -> gerenciador.getFuncionariosPorTipo(FuncionarioProducao.class);
                    default -> new ArrayList<>();
                };
                exibirTabela(filtrados, "FILTRO POR CATEGORIA");
            }
            case 5 -> {
                String mat = lerString(" Matrícula do funcionário: ");
                gerenciador.gerarHolerite(mat);
                System.out.println(GREEN + "\n [v] Holerite gerado com sucesso (arquivo .txt)!" + RESET);
            }
            default -> System.out.println(RED + " Opção inválida." + RESET);
        }
    }

    // Auxiliares de Input com Validação
    private String lerString(String label) {
        String input;
        do {
            System.out.print(label);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println(RED + " [!] Erro: O campo não pode ser vazio." + RESET);
            } else if (input.contains(",")) {
                System.out.println(RED + " [!] Erro: Não use vírgulas no preenchimento." + RESET);
                input = "";
            }
        } while (input.isEmpty());
        return input;
    }

    private String lerMatricula() {
        System.out.print(" Matrícula (vazio para gerar): ");
        String mat = scanner.nextLine().trim();
        if (mat.isEmpty()) {
            mat = gerenciador.gerarMatriculaUnica();
            System.out.println(YELLOW + " [i] Matrícula gerada: " + mat + RESET);
        }
        return mat;
    }

    private double lerDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor < 0) {
                    System.out.println(RED + " [!] Erro: O valor não pode ser negativo." + RESET);
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(RED + " [!] Erro: Digite um número válido." + RESET);
            }
        }
    }

    private int lerInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor < 0) {
                    System.out.println(RED + " [!] Erro: A quantidade não pode ser negativa." + RESET);
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(RED + " [!] Erro: Digite um número inteiro." + RESET);
            }
        }
    }

    private void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void pausar() {
        System.out.println(CYAN + "\n Pressione ENTER para continuar..." + RESET);
        scanner.nextLine();
    }
}
