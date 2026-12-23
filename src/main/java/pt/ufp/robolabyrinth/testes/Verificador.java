package pt.ufp.robolabyrinth.testes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import pt.ufp.robolabyrinth.modelo.Entidade;

/** Apoio aos testes: compara o resultado esperado com o obtido, escreve na consola e conta. */
final class Verificador {

    /** Testes que passaram. */
    private static int passou;

    /** Testes que falharam. */
    private static int falhou;

    /** Classe utilitária: não se criam objetos. */
    private Verificador() { }

    /**
     * Escreve o título de um grupo de testes.
     *
     * @param texto título
     */
    static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    /**
     * Verifica se o obtido é igual ao esperado.
     *
     * @param descricao o que se está a testar
     * @param esperado  valor esperado
     * @param obtido    valor obtido
     */
    static void igual(String descricao, Object esperado, Object obtido) {
        boolean ok = esperado == null ? obtido == null : esperado.equals(obtido);
        if (ok) {
            passou++;
            System.out.println("[OK]     " + descricao + " -> " + obtido);
        } else {
            falhou++;
            System.out.println("[FALHOU] " + descricao + " -> esperado " + esperado + ", obtido " + obtido);
        }
    }

    /**
     * Verifica se uma ação é recusada com uma exceção.
     *
     * @param descricao o que se está a testar
     * @param acao      ação que deve falhar
     */
    static void recusa(String descricao, Runnable acao) {
        String mensagem = null;
        try {
            acao.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mensagem = e.getMessage();
        }
        igual(descricao + " (" + mensagem + ")", true, mensagem != null);
    }

    /**
     * IDs de uma lista, pela ordem em que aparecem.
     *
     * @param entidades entidades
     * @return IDs
     */
    static List<String> ids(Collection<? extends Entidade> entidades) {
        List<String> ids = new ArrayList<>();
        for (Entidade e : entidades) {
            ids.add(e.getId());
        }
        return ids;
    }

    /**
     * Escreve uma lista de entidades na consola.
     *
     * @param entidades entidades a mostrar
     */
    static void mostrar(Collection<? extends Entidade> entidades) {
        for (Entidade e : entidades) {
            System.out.println("         " + e);
        }
    }

    /**
     * Escreve o total de testes.
     *
     * @return número de falhas
     */
    static int resumo() {
        System.out.println("\nTOTAL: " + passou + " passaram, " + falhou + " falharam");
        return falhou;
    }
}
