package pt.ufp.robolabyrinth.estruturas;

/**
 * Chave da árvore: valor e ID. Uma árvore só guarda um objeto por chave, por isso dois robôs com 50% de
 * bateria chocavam. Com o ID a desempatar, cada chave é única.
 *
 * @param <V> tipo do valor ordenável (Double, LocalDate, ...)
 */
public final class ChaveComposta<V extends Comparable<? super V>> implements Comparable<ChaveComposta<V>> {

    /** Valor pelo qual se ordena. */
    private final V valor;

    /** ID que desempata valores iguais; null significa "depois de todos os IDs". */
    private final String id;

    /**
     * Cria a chave.
     *
     * @param valor valor pelo qual se ordena
     * @param id    ID de desempate, ou null para ficar depois de todos os IDs
     */
    private ChaveComposta(V valor, String id) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor da chave é obrigatório");
        }
        this.valor = valor;
        this.id = id;
    }

    /**
     * Chave de uma entidade.
     *
     * @param <V>   tipo do valor
     * @param valor valor da entidade
     * @param id    ID da entidade
     * @return chave
     */
    static <V extends Comparable<? super V>> ChaveComposta<V> de(V valor, String id) {
        return new ChaveComposta<>(valor, id);
    }

    /**
     * Limite inferior de um intervalo: fica antes de todas as entidades com este valor.
     *
     * @param <V>   tipo do valor
     * @param valor valor mínimo
     * @return chave limite
     */
    static <V extends Comparable<? super V>> ChaveComposta<V> inicio(V valor) {
        return new ChaveComposta<>(valor, "");
    }

    /**
     * Limite superior de um intervalo: fica depois de todas as entidades com este valor.
     *
     * @param <V>   tipo do valor
     * @param valor valor máximo
     * @return chave limite
     */
    static <V extends Comparable<? super V>> ChaveComposta<V> fim(V valor) {
        return new ChaveComposta<>(valor, null);
    }

    /**
     * Compara primeiro pelo valor e só depois pelo ID.
     *
     * @param outra chave a comparar
     * @return negativo, zero ou positivo
     */
    @Override
    public int compareTo(ChaveComposta<V> outra) {
        int c = valor.compareTo(outra.valor);
        if (c != 0) {
            return c;
        }
        if (id == null || outra.id == null) {
            return id == outra.id ? 0 : (id == null ? 1 : -1);
        }
        return id.compareTo(outra.id);
    }

    /**
     * Duas chaves são iguais se tiverem o mesmo valor e o mesmo ID.
     *
     * @param o objeto a comparar
     * @return true se forem iguais
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ChaveComposta)) {
            return false;
        }
        ChaveComposta<?> outra = (ChaveComposta<?>) o;
        return valor.equals(outra.valor) && java.util.Objects.equals(id, outra.id);
    }

    /**
     * Código de hash coerente com o equals.
     *
     * @return código de hash
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(valor, id);
    }
}
