# Sistema de Folha de Pagamentos

Um sistema robusto para gerenciamento de funcionários e processamento de folha de pagamentos, desenvolvido em Java seguindo princípios SOLID e utilizando persistência em CSV.

## 🚀 Funcionalidades

### Gestão de Funcionários
- **Cadastro Completo:** Adição de novos funcionários com geração automática de matrícula única.
- **Múltiplos Tipos de Contratação:**
  - **Funcionário Padrão:** Salário base fixo.
  - **Funcionário Comissionado:** Salário base + comissão sobre vendas.
  - **Funcionário por Produção:** Remuneração baseada na quantidade produzida.
- **Busca e Filtragem:** 
  - Pesquisa por nome (case-insensitive).
  - Listagem ordenada por ordem alfabética.
  - Filtragem por tipo de cargo.
- **Remoção:** Exclusão de registros via matrícula.

### Processamento de Folha
- **Cálculo de Salário:** Processamento automático de salários brutos conforme o tipo de cargo.
- **Deduções:** Cálculo automático de desconto de INSS (11%).
- **Salário Líquido:** Demonstrativo final após descontos.
- **Emissão de Holerite:** Geração de arquivos `.txt` individuais detalhando os vencimentos e descontos.

### Estatísticas e Auditoria
- **Dashboard Financeiro:**
  - Cálculo do custo total da folha bruta.
  - Média salarial da empresa.
  - Identificação do maior salário.
- **Log de Auditoria:** Registro de todas as operações críticas (cadastros, remoções, geração de holerites) no arquivo `logs.txt`.

### Persistência e Segurança
- **Armazenamento CSV:** Persistência de dados no arquivo `funcionarios.csv`.
- **Tratamento de Exceções:** Sistema resiliente com exceções customizadas para matrículas duplicadas e funcionários não encontrados.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java
- **Gerenciador de Dependências:** Maven
- **Persistência:** CSV (Comunicação via File I/O)
- **Testes:** JUnit

## 📂 Estrutura do Projeto

- `src/main/java`: Código fonte da aplicação.
- `src/test/java`: Testes unitários para validação de regras de negócio.
- `funcionarios.csv`: Banco de dados em formato texto.
- `logs.txt`: Histórico de ações do sistema.

## ⚙️ Como Executar

### Pré-requisitos
- JDK 17 ou superior.
- Maven instalado.

### Comandos
1. Compilar o projeto:
   ```bash
   mvn compile
   ```
2. Executar os testes:
   ```bash
   mvn test
   ```
3. Iniciar a aplicação:
   ```bash
   mvn exec:java -Dexec.mainClass="SistemaFolha"
   ```

---
Desenvolvido como projeto prático de Programação Orientada a Objetos.
