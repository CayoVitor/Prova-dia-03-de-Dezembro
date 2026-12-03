package siga;

/**
 * Demonstra o catalogo e o ciclo de vida do emprestimo.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Emprestimo da Biblioteca - Prova Pratica ===");
        System.out.println();

        FonteExemplares fonte = new AcervoLegadoAdapter(new AcervoLegadoWS());
        CatalogoExemplares catalogo = new CatalogoExemplares(fonte);
        RelatorioColecao relatorio = new RelatorioColecao(fonte);

        System.out.println("1) Consulta ao acervo");
        System.out.println("   Disponiveis segundo o catalogo:");
        for (Exemplar item : catalogo.listarDisponiveis()) {
            System.out.println("     " + item);
        }
        relatorio.imprimir();

        System.out.println();
        System.out.println("2) Ciclo de vida do emprestimo");
        Emprestimo registro = new Emprestimo(
                new Leitor("Bruno Lima", "PROFESSOR"),
                new Exemplar("TOM-2001", "Clean Code"));
        System.out.println("   situacao inicial: " + registro.getSituacao());
        registro.emprestar();
        System.out.println("   apos emprestar: " + registro.getSituacao());
        registro.restituir();
        System.out.println("   apos restituir: " + registro.getSituacao());
        try {
            registro.anular();
        } catch (IllegalStateException erro) {
            System.out.println("   [erro] " + erro.getMessage());
        }

        VerificacaoRapida.verificar(catalogo, relatorio);
    }
}
