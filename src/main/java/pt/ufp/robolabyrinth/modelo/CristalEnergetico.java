package pt.ufp.robolabyrinth.modelo;

/**
 * Cristal que contém energia.
 */
public class CristalEnergetico extends Artefacto {

    /** Energia armazenada em kWh. */
    private double energiaArmazenada;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id                identificador único
     * @param descricao         descrição do artefacto
     * @param pesoKg            peso em kg
     * @param valorCientifico   valor científico, de 0 a 100
     * @param nivelPerigo       nível de perigo, de 0 a 10
     * @param salaAtual         sala onde está, ou null se estiver a ser transportado ou for desconhecida
     * @param energiaArmazenada energia armazenada em kWh
     */
    public CristalEnergetico(String id, String descricao, double pesoKg, double valorCientifico,
            double nivelPerigo, Sala salaAtual, double energiaArmazenada) {
        super(id, descricao, pesoKg, valorCientifico, nivelPerigo, salaAtual);
        this.energiaArmazenada = Validacao.naoNegativo(energiaArmazenada, "Energia");
    }

    /**
     * Devolve: energia armazenada em kWh.
     *
     * @return energia armazenada em kWh
     */
    public double getEnergiaArmazenada() {
        return energiaArmazenada;
    }

    /**
     * Altera: energia armazenada em kWh.
     *
     * @param energiaArmazenada novo valor
     */
    public void setEnergiaArmazenada(double energiaArmazenada) {
        this.energiaArmazenada = Validacao.naoNegativo(energiaArmazenada, "Energia");
    }

    /**
     * {@inheritDoc}
     * Num cristal conta o peso e metade da energia armazenada.
     */
    @Override
    public double calcularImpactoOperacional() {
        return getPesoKg() + 0.5 * energiaArmazenada;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " energia=" + energiaArmazenada + "kWh";
    }
}
