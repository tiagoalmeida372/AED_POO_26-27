package pt.ufp.robolabyrinth.modelo;

/**
 * Parte comum a todos os artefactos. É abstrata: só existem artefactos de um tipo concreto.
 */
public abstract class Artefacto extends Entidade {

    /** Descrição do artefacto. */
    private String descricao;

    /** Peso em kg. */
    private double pesoKg;

    /** Valor científico, de 0 a 100. */
    private double valorCientifico;

    /** Nível de perigo, de 0 a 10. */
    private double nivelPerigo;

    /** Sala onde está, ou null se estiver a ser transportado ou for desconhecida. */
    private Sala salaAtual;

    /**
     * Cria a parte comum com todos os seus atributos.
     *
     * @param id              identificador único
     * @param descricao       descrição do artefacto
     * @param pesoKg          peso em kg
     * @param valorCientifico valor científico, de 0 a 100
     * @param nivelPerigo     nível de perigo, de 0 a 10
     * @param salaAtual       sala onde está, ou null se estiver a ser transportado ou for desconhecida
     */
    protected Artefacto(String id, String descricao, double pesoKg, double valorCientifico,
            double nivelPerigo, Sala salaAtual) {
        super(id);
        this.descricao = Validacao.texto(descricao, "Descrição");
        this.pesoKg = Validacao.naoNegativo(pesoKg, "Peso");
        this.valorCientifico = Validacao.entre(valorCientifico, 0, 100, "Valor científico");
        this.nivelPerigo = Validacao.entre(nivelPerigo, 0, 10, "Nível de perigo");
        this.salaAtual = salaAtual;
    }

    /**
     * Devolve: descrição do artefacto.
     *
     * @return descrição do artefacto
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Altera: descrição do artefacto.
     *
     * @param descricao novo valor
     */
    public void setDescricao(String descricao) {
        this.descricao = Validacao.texto(descricao, "Descrição");
    }

    /**
     * Devolve: peso em kg.
     *
     * @return peso em kg
     */
    public double getPesoKg() {
        return pesoKg;
    }

    /**
     * Altera: peso em kg.
     *
     * @param pesoKg novo valor
     */
    public void setPesoKg(double pesoKg) {
        this.pesoKg = Validacao.naoNegativo(pesoKg, "Peso");
    }

    /**
     * Devolve: valor científico, de 0 a 100.
     *
     * @return valor científico, de 0 a 100
     */
    public double getValorCientifico() {
        return valorCientifico;
    }

    /**
     * Altera: valor científico, de 0 a 100.
     *
     * @param valorCientifico novo valor
     */
    public void setValorCientifico(double valorCientifico) {
        this.valorCientifico = Validacao.entre(valorCientifico, 0, 100, "Valor científico");
    }

    /**
     * Devolve: nível de perigo, de 0 a 10.
     *
     * @return nível de perigo, de 0 a 10
     */
    public double getNivelPerigo() {
        return nivelPerigo;
    }

    /**
     * Altera: nível de perigo, de 0 a 10.
     *
     * @param nivelPerigo novo valor
     */
    public void setNivelPerigo(double nivelPerigo) {
        this.nivelPerigo = Validacao.entre(nivelPerigo, 0, 10, "Nível de perigo");
    }

    /**
     * Devolve: sala onde está, ou null se estiver a ser transportado ou for desconhecida.
     *
     * @return sala onde está, ou null se estiver a ser transportado ou for desconhecida
     */
    public Sala getSalaAtual() {
        return salaAtual;
    }

    /**
     * Altera: sala onde está, ou null se estiver a ser transportado ou for desconhecida.
     *
     * @param salaAtual novo valor
     */
    public void setSalaAtual(Sala salaAtual) {
        this.salaAtual = salaAtual;
    }

    /**
     * Impacto operacional: quanto custa ao robô lidar com o artefacto. Cada tipo calcula à sua maneira.
     *
     * @return impacto (quanto maior, pior)
     */
    public abstract double calcularImpactoOperacional();

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " " + descricao + " peso=" + pesoKg + "kg valor=" + valorCientifico
                + " perigo=" + nivelPerigo + " sala=" + (salaAtual == null ? "-" : salaAtual.getId());
    }
}
