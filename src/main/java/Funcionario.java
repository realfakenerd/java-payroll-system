/**
 * Classe abstrata que representa a entidade base de um Funcionário.
 * Define os atributos e comportamentos comuns a todos os tipos de colaboradores.
 */
public abstract class Funcionario {
    /** Nome completo do funcionário. */
    protected String nome;
    /** Número de registro único (matrícula). */
    protected String matricula;
    /** Salário base fixo para todos os funcionários: R$ 2.000,00. */
    protected static final double SALARIO_BASE = 2000.00;
    /** Taxa de desconto do INSS (11%). */
    protected static final double TAXA_INSS = 0.11;

    /**
     * Construtor base para inicializar um funcionário.
     * @param nome Nome completo do colaborador.
     * @param matricula Número de registro único.
     */
    public Funcionario(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    /**
     * Calcula o salário bruto do funcionário de acordo com seu tipo de vínculo.
     * @return O valor do salário bruto.
     */
    public abstract double calcularSalario();

    /**
     * Calcula o valor do desconto do INSS baseado no salário bruto.
     * @return O valor do desconto.
     */
    public double calcularDesconto() {
        return calcularSalario() * TAXA_INSS;
    }

    /**
     * Calcula o salário líquido (Salário Bruto - Descontos).
     * @return O valor final a ser recebido pelo funcionário.
     */
    public double calcularSalarioLiquido() {
        return calcularSalario() - calcularDesconto();
    }

    /**
     * Converte o objeto para uma linha formatada em CSV para persistência.
     * @return String contendo os dados do funcionário separados por vírgula.
     */
    public abstract String toCsvRow();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return matricula.equals(that.matricula);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(matricula);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\nMatrícula: " + matricula + "\nSalário Final: R$ " + String.format("%.2f", calcularSalario());
    }
}
