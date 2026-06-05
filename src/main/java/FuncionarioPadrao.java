/**
 * Representa um funcionário que recebe apenas o salário base fixo.
 */
public class FuncionarioPadrao extends Funcionario {
    /**
     * @param nome Nome do funcionário.
     * @param matricula Matrícula única.
     */
    public FuncionarioPadrao(String nome, String matricula) {
        super(nome, matricula);
    }

    /**
     * @return O salário bruto (apenas salário base).
     */
    @Override
    public double calcularSalario() {
        return SALARIO_BASE;
    }

    @Override
    public String toCsvRow() {
        return "PADRAO," + nome + "," + matricula;
    }
}
