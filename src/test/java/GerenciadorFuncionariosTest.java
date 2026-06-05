import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;

public class GerenciadorFuncionariosTest {
    private GerenciadorFuncionarios gerenciador;

    @BeforeEach
    public void setup() {
        // Limpar o arquivo de persistência para os testes
        File file = new File("funcionarios.csv");
        if (file.exists()) {
            file.delete();
        }
        FuncionarioRepository repository = new CsvFuncionarioRepository();
        AuditLogger logger = new AuditLogger();
        gerenciador = new GerenciadorFuncionarios(repository, logger);
    }

    @Test
    public void testMatriculaUnica() {
        Funcionario f1 = new FuncionarioPadrao("Joao", "101");
        Funcionario f2 = new FuncionarioPadrao("Maria", "101");

        gerenciador.adicionarFuncionario(f1);
        
        // Deve lançar exceção ao tentar adicionar mesma matrícula
        Exception exception = assertThrows(MatriculaDuplicadaException.class, () -> {
            gerenciador.adicionarFuncionario(f2);
        });

        assertTrue(exception.getMessage().contains("101"));
        assertEquals(1, gerenciador.totalFuncionarios(), "Deveria ter apenas 1 funcionário na lista");
    }

    @Test
    public void testAdicaoFuncionariosDiferentes() {
        gerenciador.adicionarFuncionario(new FuncionarioPadrao("Joao", "101"));
        gerenciador.adicionarFuncionario(new FuncionarioPadrao("Maria", "102"));
        assertEquals(2, gerenciador.totalFuncionarios());
    }

    @Test
    public void testImutabilidadeLista() {
        gerenciador.adicionarFuncionario(new FuncionarioPadrao("Joao", "101"));
        var lista = gerenciador.getListaFuncionarios();
        
        // Tentar modificar a lista externa não deve afetar o gerenciador
        try {
            lista.add(new FuncionarioPadrao("Hack", "999"));
        } catch (Exception e) {
            // Algumas listas de retorno podem ser imutáveis por padrão
        }
        
        assertEquals(1, gerenciador.totalFuncionarios(), "A lista interna não deve ser alterada externamente");
    }
}
