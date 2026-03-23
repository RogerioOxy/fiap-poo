package br.com.fiapride.model;

/**
 * Classe que representa um Veiculo da frota do FiapRide.
 *
 * @author Rogerio Deligi Ferreira Filho - RM:561942
 * @author Maria Fernanda Garavelli Dantas - RM:562686
 *
 * REFATORACAO APLICADA (Codigo Legado -> Codigo Limpo):
 *
 * [Aula 01 - Fundamentos de OO: Classes e Objetos]
 * - Nome da classe: "veiculos" -> "Veiculo" (PascalCase, singular, substantivo)
 * - Atributos renomeados para nomes significativos (Clean Code - Uncle Bob)
 * - Tipo corrigido: int -> double para nivelCombustivel (valores fracionarios)
 *
 * [Aula 02 - Metodos e Comportamentos]
 * - Metodos renomeados para verbos no infinitivo com Guard Clause Pattern
 * - Parametros com nomes significativos (v -> quantidade)
 * - Regras de negocio dentro dos metodos (validacao com if + return)
 *
 * [Aula 03 - Encapsulamento (Getters e Setters)]
 * - Todos os atributos mudaram de public para private
 * - Getters publicos para leitura segura
 * - Setters privados para controle interno com validacao
 * - Construtor obrigatorio garante objeto valido desde o nascimento
 */
public class Veiculo {

    // ==========================================
    // ATRIBUTOS (private - Encapsulamento, Aula 03)
    // ==========================================

    // Antes: public String individuo -> Agora: private String proprietario
    // Motivo: "individuo" nao revela o papel no contexto. "proprietario" e claro.
    private String proprietario;

    // Antes: public String pl -> Agora: private String placa
    // Motivo: "pl" e uma abreviacao obscura. "placa" e pronunciavel e significativo.
    private String placa;

    // Antes: public int gas -> Agora: private double nivelCombustivel
    // Motivo 1: "gas" e vago. "nivelCombustivel" e autoexplicativo.
    // Motivo 2: Combustivel pode ser fracionario (ex: 25.5 litros), int truncaria.
    private double nivelCombustivel;

    // ==========================================
    // CONSTRUTOR (Aula 03 - Garante objeto valido desde o nascimento)
    // ==========================================
    // Antes: nao existia construtor. O estagiario criava o objeto vazio
    //        e setava atributos um por um (podia esquecer dados ou setar gas = -10).
    // Agora: obrigatorio informar proprietario e placa na criacao.
    //        Combustivel comeca em 0 (padrao logico: carro novo, tanque vazio).
    public Veiculo(String proprietario, String placa) {
        this.setProprietario(proprietario);
        this.setPlaca(placa);
        this.setNivelCombustivel(0);
    }

    // ==========================================
    // METODOS DE NEGOCIO (Aula 02 - Comportamentos com regras)
    // ==========================================

    /**
     * Abastece o veiculo com uma quantidade de combustivel.
     * Regra de Negocio: A quantidade deve ser maior que zero.
     *
     * Antes: public void adicionar(int v) - sem validacao, nome generico
     * Agora: nome claro (verbo no infinitivo) + parametro significativo + validacao
     *
     * @param quantidade Litros de combustivel a adicionar (deve ser > 0)
     */
    public void abastecerCombustivel(double quantidade) {
        // Guard Clause: Rejeita valores invalidos antes de processar
        if (quantidade <= 0) {
            System.out.println("Erro: A quantidade de combustivel deve ser maior que zero.");
            return; // Interrompe a execucao do metodo
        }
        this.nivelCombustivel += quantidade;
        System.out.println("Abastecimento realizado! Nivel de combustivel: " + this.nivelCombustivel + " litros");
    }

    /**
     * Consome combustivel ao realizar uma viagem.
     * Regra de Negocio 1: A quantidade deve ser maior que zero.
     * Regra de Negocio 2: O veiculo deve ter combustivel suficiente.
     *
     * Antes: public void gasta(double v) - sem validacao, nome generico
     * Agora: nome claro + parametro significativo + dupla validacao
     *
     * @param quantidade Litros de combustivel a consumir (deve ser > 0 e <= nivelCombustivel)
     */
    public void consumirCombustivel(double quantidade) {
        // Guard Clause 1: Rejeita valores invalidos
        if (quantidade <= 0) {
            System.out.println("Erro: A quantidade de consumo deve ser maior que zero.");
            return;
        }
        // Guard Clause 2: Verifica se ha combustivel suficiente
        if (this.nivelCombustivel < quantidade) {
            System.out.println("Erro: Combustivel insuficiente para realizar a viagem.");
            return;
        }
        this.nivelCombustivel -= quantidade;
        System.out.println("Viagem realizada! Combustivel restante: " + this.nivelCombustivel + " litros");
    }

    // ==========================================
    // GETTERS - Publicos (Aula 03 - Leitura segura)
    // ==========================================
    // Os getters permitem que outras classes LEIAM os dados,
    // mas nao consigam ALTERAR diretamente. E como dar uma
    // COPIA de um documento, em vez de entregar o ORIGINAL.

    public String getProprietario() {
        return this.proprietario;
    }

    public String getPlaca() {
        return this.placa;
    }

    public double getNivelCombustivel() {
        return this.nivelCombustivel;
    }

    // ==========================================
    // SETTERS - Privados (Aula 03 - Controle interno)
    // ==========================================
    // Os setters sao PRIVATE porque nao queremos que outras classes
    // alterem os dados diretamente. O acesso externo deve ser feito
    // pelos metodos de negocio (abastecerCombustivel, consumirCombustivel)
    // que contem as regras de validacao.
    //
    // Analogia: O cofre do caixa eletronico (private) so e acessado
    // pela maquina internamente, nunca pelo cliente diretamente.

    private void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    private void setNivelCombustivel(double nivelCombustivel) {
        // Ultima barreira de seguranca: impede combustivel negativo
        if (nivelCombustivel >= 0) {
            this.nivelCombustivel = nivelCombustivel;
        } else {
            System.out.println("Erro de Seguranca: Tentativa de definir combustivel negativo bloqueada!");
        }
    }
}
