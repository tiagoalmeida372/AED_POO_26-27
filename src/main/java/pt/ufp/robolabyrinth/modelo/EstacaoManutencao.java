package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDate;

/**
 * Estação onde os robôs carregam e são reparados. Está instalada numa sala.
 */
public class EstacaoManutencao extends Entidade {

    /** Nome da estação. */
    private String nome;

    /** Sala onde está instalada. */
    private Sala sala;

    /** Percentagem de bateria carregada por minuto. */
    private double potenciaCarga;

    /** Data da última revisão. */
    private LocalDate dataUltimaRevisao;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id                identificador único
     * @param nome              nome da estação
     * @param sala              sala onde está instalada
     * @param potenciaCarga     percentagem de bateria carregada por minuto
     * @param dataUltimaRevisao data da última revisão
     */
    public EstacaoManutencao(String id, String nome, Sala sala, double potenciaCarga,
            LocalDate dataUltimaRevisao) {
        super(id);
        this.nome = Validacao.texto(nome, "Nome");
        this.sala = Validacao.obrigatorio(sala, "Sala");
        this.potenciaCarga = Validacao.naoNegativo(potenciaCarga, "Potência de carga");
        this.dataUltimaRevisao = Validacao.obrigatorio(dataUltimaRevisao, "Data da última revisão");
    }

    /**
     * Devolve: nome da estação.
     *
     * @return nome da estação
     */
    public String getNome() {
        return nome;
    }

    /**
     * Altera: nome da estação.
     *
     * @param nome novo valor
     */
    public void setNome(String nome) {
        this.nome = Validacao.texto(nome, "Nome");
    }

    /**
     * Devolve: sala onde está instalada.
     *
     * @return sala onde está instalada
     */
    public Sala getSala() {
        return sala;
    }

    /**
     * Altera: sala onde está instalada.
     *
     * @param sala novo valor
     */
    public void setSala(Sala sala) {
        this.sala = Validacao.obrigatorio(sala, "Sala");
    }

    /**
     * Devolve: percentagem de bateria carregada por minuto.
     *
     * @return percentagem de bateria carregada por minuto
     */
    public double getPotenciaCarga() {
        return potenciaCarga;
    }

    /**
     * Altera: percentagem de bateria carregada por minuto.
     *
     * @param potenciaCarga novo valor
     */
    public void setPotenciaCarga(double potenciaCarga) {
        this.potenciaCarga = Validacao.naoNegativo(potenciaCarga, "Potência de carga");
    }

    /**
     * Devolve: data da última revisão.
     *
     * @return data da última revisão
     */
    public LocalDate getDataUltimaRevisao() {
        return dataUltimaRevisao;
    }

    /**
     * Altera: data da última revisão.
     *
     * @param dataUltimaRevisao novo valor
     */
    public void setDataUltimaRevisao(LocalDate dataUltimaRevisao) {
        this.dataUltimaRevisao = Validacao.obrigatorio(dataUltimaRevisao, "Data da última revisão");
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " " + nome + " sala=" + sala.getId() + " potência=" + potenciaCarga
                + " revisão=" + dataUltimaRevisao;
    }
}
