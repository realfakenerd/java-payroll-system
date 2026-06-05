/**
 * Representa um funcionário que recebe salário base acrescido de comissão sobre vendas.
 */
public class FuncionarioComissionado extends Funcionario {
    private double vendas;
    private double percentualComissao;

    /**
     * @param nome Nome do funcionário.
     * @param matricula Matrícula única.
     * @param vendas Valor total de vendas no período.
     * @param percentualComissao Percentual de comissão (ex: 5 para 5%).
     */
    public FuncionarioComissionado(String nome, String matricula, double vendas, double percentualComissao) {
        super(nome, matricula);
        this.vendas = vendas;
        this.percentualComissao = percentualComissao;
    }

    /**
     * Calcula o salário: Salário Base + (Vendas * Comissão / 100).
     * @return O salário bruto calculado.
     */
    @Override
    public double calcularSalario() {
        return SALARIO_BASE + (vendas * percentualComissao / 100);
    }

    @Override
    public String toCsvRow() {
        return "COMISSIONADO," + nome + "," + matricula + "," + vendas + "," + percentualComissao;
    }

    public double getVendas() {
        return vendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }
}
