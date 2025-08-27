import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Classe responsável por gerenciar devoluções.
 */
class GerenteEmprestimo {

    /**
     * Calcula multa em caso de atraso e atualiza o usuário.
     *  Usuário que fez o empréstimo
     *  Item emprestado
     *  Data real da devolução
     */
    void devolve(Usuario usuario, Item item, LocalDate dataDevolucao) {
        long diasAtraso = ChronoUnit.DAYS.between(item.getDataPrevistaDevolucao(), dataDevolucao);
        if (diasAtraso > 0) {
            double multa = diasAtraso * 2.0;
            usuario.adicionarMulta(multa);
        }
    }
}

