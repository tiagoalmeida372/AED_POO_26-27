package pt.ufp.robolabyrinth.modelo;

/**
 * Relíquia tecnológica de uma época antiga.
 */
public class ReliquiaTecnologica extends Artefacto {

    /** Ano de origem. */
    private int anoOrigem;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id              identificador único
     * @param descricao       descrição do artefacto
     * @param pesoKg          peso em kg
     * @param valorCientifico valor científico, de 0 a 100
     * @param nivelPerigo     nível de perigo, de 0 a 10
     * @param salaAtual       sala onde está, ou null se estiver a ser transportado ou for desconhecida
     * @param anoOrigem       ano de origem
     */
    public ReliquiaTecnologica(String id, String descricao, double pesoKg, double valorCientifico,
            double nivelPerigo, Sala salaAtual, int anoOrigem) {
        super(id, descricao, pesoKg, valorCientifico, nivelPerigo, salaAtual);
        this.anoOrigem = anoOrigem;
    }

    /**
     * Devolve: ano de origem.
     *
     * @return ano de origem
     */
    public int getAnoOrigem() {
        return anoOrigem;
    }

    /**
     * Altera: ano de origem.
     *
     * @param anoOrigem novo valor
     */
    public void setAnoOrigem(int anoOrigem) {
        this.anoOrigem = anoOrigem;
    }

    /**
     * {@inheritDoc}
     * Numa relíquia só conta o peso.
     */
    @Override
    public double calcularImpactoOperacional() {
        return getPesoKg();
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " ano=" + anoOrigem;
    }
}
