package pt.ufp.robolabyrinth.modelo;

/**
 * Material radioativo, perigoso para os robôs.
 */
public class MaterialRadioativo extends Artefacto {

    /** Radiação emitida em mSv/h. */
    private double radiacao;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id              identificador único
     * @param descricao       descrição do artefacto
     * @param pesoKg          peso em kg
     * @param valorCientifico valor científico, de 0 a 100
     * @param nivelPerigo     nível de perigo, de 0 a 10
     * @param salaAtual       sala onde está, ou null se estiver a ser transportado ou for desconhecida
     * @param radiacao        radiação emitida em mSv/h
     */
    public MaterialRadioativo(String id, String descricao, double pesoKg, double valorCientifico,
            double nivelPerigo, Sala salaAtual, double radiacao) {
        super(id, descricao, pesoKg, valorCientifico, nivelPerigo, salaAtual);
        this.radiacao = Validacao.naoNegativo(radiacao, "Radiação");
    }

    /**
     * Devolve: radiação emitida em mSv/h.
     *
     * @return radiação emitida em mSv/h
     */
    public double getRadiacao() {
        return radiacao;
    }

    /**
     * Altera: radiação emitida em mSv/h.
     *
     * @param radiacao novo valor
     */
    public void setRadiacao(double radiacao) {
        this.radiacao = Validacao.naoNegativo(radiacao, "Radiação");
    }

    /**
     * {@inheritDoc}
     * Num material radioativo conta o peso, o dobro da radiação e o nível de perigo.
     */
    @Override
    public double calcularImpactoOperacional() {
        return getPesoKg() + 2 * radiacao + getNivelPerigo();
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " radiação=" + radiacao + "mSv/h";
    }
}
