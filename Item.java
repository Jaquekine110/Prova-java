import java.time.LocalDate;

/**
 * Classe que representa o item (livro).
 */
class Item {
    int id;
    String titulo;
    LocalDate dataPrevistaDevolucao;

    /**
     * Construtor do item.
     * Identificador do item
     *  Título do item
     *  Data prevista para devolução
     */
    Item(int id, String titulo, LocalDate dataPrevistaDevolucao) {
        this.id = id;
        this.titulo = titulo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    /**
     * Retorna a data prevista de devolução.
     */
    LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }
}
