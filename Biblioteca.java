import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Classe principal para simular o sistema da biblioteca.
 */
public class Biblioteca {

    /**
     * Método principal para rodar a simulação.
     */
    public static void Main(String[] args) {
        // Criando usuário
        Usuario u1 = new Usuario("Leila", 657);

        // Criando livro e a data prevista de devolução
        Item livro = new Item(981, "Senhor da Chuva", LocalDate.of(2025, 8, 27));

        // Criando gerente de empréstimo
        GerenteEmprestimo gerente = new GerenteEmprestimo();

        // Simulando devolução com atraso
        gerente.devolve(u1, livro, LocalDate.of(2025, 9, 30));

        // Mostrando no console a multa final
        System.out.println("Multa total do " + u1.getNome() + ": R$" + u1.getMulta());
    }
}


