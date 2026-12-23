package pt.ufp.robolabyrinth.modelo;

/**
 * Raiz da hierarquia: tudo o que é guardado na base de dados tem um ID único.
 * O ID é imutável, porque é a chave nas tabelas de símbolos.
 */
public abstract class Entidade {

    /** Identificador único da entidade. */
    private final String id;

    /**
     * Cria uma entidade.
     *
     * @param id identificador único, não vazio
     */
    protected Entidade(String id) {
        this.id = Validacao.texto(id, "ID");
    }

    /**
     * Devolve o identificador.
     *
     * @return ID único
     */
    public String getId() {
        return id;
    }

    /**
     * Nome do tipo concreto da entidade (por exemplo "RoboExplorador").
     *
     * @return nome da classe concreta
     */
    public String getTipo() {
        return getClass().getSimpleName();
    }

    /**
     * Descrição legível, usada nas listagens e no arquivo.
     *
     * @return tipo e ID
     */
    @Override
    public String toString() {
        return getTipo() + "[" + id + "]";
    }
}
