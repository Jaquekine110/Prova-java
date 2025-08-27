/**
 * Classe que representa um usuário da biblioteca.
 */
class Usuario {
    String nome;
    int id;
    double multa;

    /**
     * Construtor do usuário.
     *   Nome do usuário
     *  id Identificador do usuário
     */
    Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
        this.multa = 0.0;
    }

    /**
     * Retorna o nome do usuário.
     */
    String getNome() {
        return nome;
    }

    /**
     * Retorna o valor atual da multa do usuário.
     */
    double getMulta() {
        return multa;
    }

    /**
     * Adiciona valor à multa do usuário.
     *  Valor a ser adicionado
     */
    void adicionarMulta(double valor) {
        this.multa += valor;
    }
}

