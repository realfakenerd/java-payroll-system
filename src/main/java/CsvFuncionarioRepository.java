import java.io.*;
import java.util.ArrayList;

/**
 * Implementação de repositório que utiliza arquivos CSV para persistência de dados.
 */
public class CsvFuncionarioRepository implements FuncionarioRepository {
    private static final String FILE_NAME = "funcionarios.csv";

    @Override
    public void salvarTodos(ArrayList<Funcionario> funcionarios) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Funcionario f : funcionarios) {
                writer.println(f.toCsvRow());
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar dados: " + e.getMessage());
        }
    }

    /**
     * Lê o arquivo CSV e reconstrói a lista de objetos funcionários.
     * Suporta os tipos PADRAO, COMISSIONADO e PRODUCAO.
     * @return Lista de funcionários reconstruída do arquivo.
     */
    @Override
    public ArrayList<Funcionario> carregarTodos() {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return funcionarios;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length < 3) continue;
                
                String tipo = partes[0];
                String nome = partes[1];
                String matricula = partes[2];

                switch (tipo) {
                    case "PADRAO":
                        funcionarios.add(new FuncionarioPadrao(nome, matricula));
                        break;
                    case "COMISSIONADO":
                        if (partes.length >= 5) {
                            double vendas = Double.parseDouble(partes[3]);
                            double comissao = Double.parseDouble(partes[4]);
                            funcionarios.add(new FuncionarioComissionado(nome, matricula, vendas, comissao));
                        }
                        break;
                    case "PRODUCAO":
                        if (partes.length >= 5) {
                            int qtd = Integer.parseInt(partes[3]);
                            double valor = Double.parseDouble(partes[4]);
                            funcionarios.add(new FuncionarioProducao(nome, matricula, qtd, valor));
                        }
                        break;
                }
            }
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Erro ao carregar dados: " + e.getMessage());
        }
        return funcionarios;
    }
}
