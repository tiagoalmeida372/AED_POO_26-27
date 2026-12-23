package pt.ufp.robolabyrinth.gestao;

/** Critérios das pesquisas. Regra única: um critério a null é ignorado (é assim que se faz o "e/ou"). */
final class Criterios {

    /** Classe utilitária: não se criam objetos. */
    private Criterios() { }

    /**
     * Verifica se um valor está entre dois limites (inclusive).
     *
     * @param <V>   tipo do valor
     * @param valor valor a verificar
     * @param min   mínimo, ou null para ignorar
     * @param max   máximo, ou null para ignorar
     * @return true se estiver dentro
     */
    static <V extends Comparable<? super V>> boolean entre(V valor, V min, V max) {
        return (min == null || valor.compareTo(min) >= 0) && (max == null || valor.compareTo(max) <= 0);
    }

    /**
     * Verifica se um texto contém outro, sem distinguir maiúsculas de minúsculas.
     *
     * @param texto     texto onde procurar
     * @param substring texto a procurar, ou null para ignorar
     * @return true se contiver
     */
    static boolean contem(String texto, String substring) {
        return substring == null || texto.toLowerCase().contains(substring.toLowerCase());
    }

    /**
     * Verifica se um objeto é de um tipo ou de uma subclasse (pesquisa polimórfica).
     *
     * @param objeto objeto a verificar
     * @param tipo   classe pretendida, ou null para ignorar
     * @return true se for desse tipo
     */
    static boolean tipo(Object objeto, Class<?> tipo) {
        return tipo == null || tipo.isInstance(objeto);
    }

    /**
     * Verifica se dois valores são iguais.
     *
     * @param valor     valor a verificar
     * @param pretendido valor pretendido, ou null para ignorar
     * @return true se forem iguais
     */
    static boolean igual(Object valor, Object pretendido) {
        return pretendido == null || pretendido.equals(valor);
    }
}
