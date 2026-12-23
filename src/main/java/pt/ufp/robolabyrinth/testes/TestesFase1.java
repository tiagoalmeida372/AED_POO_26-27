package pt.ufp.robolabyrinth.testes;

/** R5: corre todos os testes da Fase 1. É esta a classe a executar no IntelliJ. */
public final class TestesFase1 {

    /** Classe de testes: não se criam objetos. */
    private TestesFase1() { }

    /**
     * Corre os testes, requisito a requisito. Termina com código 1 se algum falhar.
     *
     * @param args não usado
     */
    public static void main(String[] args) {
        TestesR1.executar();
        TestesR2.executar();
        TestesR3.executar();
        TestesR4.executar();
        if (Verificador.resumo() > 0) {
            System.exit(1);
        }
    }
}
