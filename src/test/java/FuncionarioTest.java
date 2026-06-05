import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FuncionarioTest {

    @Test
    public void testSalarioFuncionarioPadrao() {
        FuncionarioPadrao f = new FuncionarioPadrao("Teste", "123");
        assertEquals(2000.00, f.calcularSalario(), 0.001);
    }

    @Test
    public void testSalarioFuncionarioComissionado() {
        // Salário Base (2000) + Comissão (1000 * 10 / 100 = 100) = 2100
        FuncionarioComissionado f = new FuncionarioComissionado("Teste", "124", 1000.0, 10.0);
        assertEquals(2100.00, f.calcularSalario(), 0.001);
    }

    @Test
    public void testSalarioFuncionarioProducao() {
        // Salário Base (2000) + Bônus (50 peças * 2.0 cada = 100) = 2100
        FuncionarioProducao f = new FuncionarioProducao("Teste", "125", 50, 2.0);
        assertEquals(2100.00, f.calcularSalario(), 0.001);
    }
}
