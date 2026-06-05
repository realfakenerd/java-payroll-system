/**
 * Representa um funcionário que recebe salário base acrescido de bônus por produtividade (peças produzidas).
 */
public class FuncionarioProducao extends Funcionario {
    private int quantidadeProduzida;
    private double valorPorPeca;

    /**
     * @param nome Nome do funcionário.
     * @param matricula Matrícula única.
     * @param quantidadeProduzida Quantidade de peças produzidas.
     * @param valorPorPeca Valor pago por cada peça produzida.
     */
    public FuncionarioProducao(String nome, String matricula, int quantidadeProduzida, double valorPorPeca) {
        super(nome, matricula);
        this.quantidadeProduzida = quantidadeProduzida;
        this.valorPorPeca = valorPorPeca;
    }

    /**
     * Calcula o salário: Salário Base + (Quantidade * Valor por Peça).
     * @return O salário bruto calculado.
     */
    @Override
    public double calcularSalario() {
        return SALARIO_BASE + (quantidadeProduzida * valorPorPeca);
    }

    @Override
    public String toCsvRow() {
        return "PRODUCAO," + nome + "," + matricula + "," + quantidadeProduzida + "," + valorPorPeca;
    }

    public int getQuantidadeProduzida() {
        return quantidadeProduzida;
    }

    public double getValorPorPeca() {
        return valorPorPeca;
    }
}
