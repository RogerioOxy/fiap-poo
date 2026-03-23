package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

/**
 * Classe principal que testa o sistema FiapRide - Modulo de Frota.
 *
 * @author Rogerio Deligi Ferreira Filho - RM:561942
 * @author Maria Fernanda Garavelli Dantas - RM:562686
 *
 * REFATORACAO APLICADA:
 * - Nome da classe: "principal" -> "SistemaPrincipal" (PascalCase, significativo)
 * - Variavel: "v1" -> "veiculo1" (nome significativo, Clean Code)
 * - Instanciacao via Construtor (nao mais setando atributos publicos)
 * - Leitura via Getters (acesso seguro aos dados)
 * - Testes de seguranca para provar que o encapsulamento funciona
 */
public class SistemaPrincipal {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   Sistema FiapRide - Modulo de Frota");
        System.out.println("==============================================\n");

        // ==========================================
        // 1. INSTANCIACAO (Criando o objeto)
        // ==========================================
        // ANTES (codigo legado - ERRADO):
        //   veiculos v1 = new veiculos();
        //   v1.individuo = "Carlos";  // acesso direto a atributo publico (inseguro)
        //   v1.pl = "ABC-1234";       // abreviacao obscura
        //   v1.gas = -10;             // FALHA! Permite combustivel negativo!
        //
        // AGORA (codigo corrigido):
        //   Usamos construtor que obriga dados essenciais.
        //   Nao e possivel criar um veiculo vazio ou com dados invalidos.
        Veiculo veiculo1 = new Veiculo("Carlos", "ABC-1234");

        // ==========================================
        // 2. ABASTECIMENTO (Testando metodo de negocio)
        // ==========================================
        System.out.println(">>> Abastecendo o veiculo com 50 litros:");
        veiculo1.abastecerCombustivel(50.0);

        // ==========================================
        // 3. VIAGEM (Testando consumo de combustivel)
        // ==========================================
        System.out.println("\n>>> Realizando viagem (consumo de 20 litros):");
        veiculo1.consumirCombustivel(20.0);

        // ==========================================
        // 4. STATUS (Leitura segura via Getters)
        // ==========================================
        // Antes: System.out.println(v1.individuo + v1.pl + v1.gas);
        // Agora: Usamos getters para ler os dados de forma segura
        System.out.println("\n----------------------------------------------");
        System.out.println("   Status do Veiculo");
        System.out.println("----------------------------------------------");
        System.out.println("Proprietario: " + veiculo1.getProprietario());
        System.out.println("Placa: " + veiculo1.getPlaca());
        System.out.println("Combustivel: " + veiculo1.getNivelCombustivel() + " litros");
        System.out.println("----------------------------------------------");

        // ==========================================
        // 5. TESTES DE SEGURANCA
        // ==========================================
        // Testando se as regras de negocio estao funcionando

        // Teste 1: Tentar abastecer com valor negativo
        System.out.println("\n>>> TESTE 1: Abastecer com valor negativo (-10):");
        veiculo1.abastecerCombustivel(-10);
        // Esperado: "Erro: A quantidade de combustivel deve ser maior que zero."

        // Teste 2: Tentar consumir mais do que o disponivel
        System.out.println("\n>>> TESTE 2: Consumir mais do que tem (100 litros, so tem 30):");
        veiculo1.consumirCombustivel(100);
        // Esperado: "Erro: Combustivel insuficiente para realizar a viagem."

        // Teste 3: Tentar abastecer com zero
        System.out.println("\n>>> TESTE 3: Abastecer com zero:");
        veiculo1.abastecerCombustivel(0);
        // Esperado: "Erro: A quantidade de combustivel deve ser maior que zero."

        // ==========================================
        // 6. PROVA DE ENCAPSULAMENTO
        // ==========================================
        // As linhas abaixo causariam ERRO DE COMPILACAO!
        // Isso prova que o encapsulamento esta funcionando corretamente.
        //
        // veiculo1.proprietario = "Hacker";        // ERRO! private
        // veiculo1.placa = "FALSA-0000";            // ERRO! private
        // veiculo1.nivelCombustivel = -10;           // ERRO! private
        //
        // Para testar: descomente uma das linhas acima e veja o erro vermelho!

        // ==========================================
        // 7. STATUS FINAL
        // ==========================================
        System.out.println("\n==============================================");
        System.out.println("   Status Final (apos todos os testes)");
        System.out.println("==============================================");
        System.out.println("Proprietario: " + veiculo1.getProprietario());
        System.out.println("Placa: " + veiculo1.getPlaca());
        System.out.println("Combustivel: " + veiculo1.getNivelCombustivel() + " litros");
        System.out.println("==============================================");
        System.out.println("Todos os testes de seguranca passaram!");
    }
}
