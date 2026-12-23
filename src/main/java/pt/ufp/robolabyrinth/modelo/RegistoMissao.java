package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDateTime;

/**
 * Registo de uma recolha: que robô apanhou que artefacto, onde e quando.
 * Não se altera depois de criado, exceto a energia.
 */
public class RegistoMissao extends Entidade {

    /** Robô que fez a recolha. */
    private final Robo robo;

    /** Artefacto recolhido. */
    private final Artefacto artefacto;

    /** Sala onde foi recolhido. */
    private final Sala sala;

    /** Data e hora da recolha. */
    private final LocalDateTime timestamp;

    /** Peso do artefacto no momento da recolha, em kg. */
    private final double pesoRecolhidoKg;

    /** Percentagem de bateria gasta. */
    private double energiaGasta;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id              identificador único
     * @param robo            robô que fez a recolha
     * @param artefacto       artefacto recolhido
     * @param sala            sala onde foi recolhido
     * @param timestamp       data e hora da recolha
     * @param pesoRecolhidoKg peso do artefacto no momento da recolha, em kg
     * @param energiaGasta    percentagem de bateria gasta
     */
    public RegistoMissao(String id, Robo robo, Artefacto artefacto, Sala sala, LocalDateTime timestamp,
            double pesoRecolhidoKg, double energiaGasta) {
        super(id);
        this.robo = Validacao.obrigatorio(robo, "Robô");
        this.artefacto = Validacao.obrigatorio(artefacto, "Artefacto");
        this.sala = Validacao.obrigatorio(sala, "Sala");
        this.timestamp = Validacao.obrigatorio(timestamp, "Timestamp");
        this.pesoRecolhidoKg = Validacao.naoNegativo(pesoRecolhidoKg, "Peso recolhido");
        this.energiaGasta = Validacao.entre(energiaGasta, 0, 100, "Energia gasta");
    }

    /**
     * Devolve: robô que fez a recolha.
     *
     * @return robô que fez a recolha
     */
    public Robo getRobo() {
        return robo;
    }

    /**
     * Devolve: artefacto recolhido.
     *
     * @return artefacto recolhido
     */
    public Artefacto getArtefacto() {
        return artefacto;
    }

    /**
     * Devolve: sala onde foi recolhido.
     *
     * @return sala onde foi recolhido
     */
    public Sala getSala() {
        return sala;
    }

    /**
     * Devolve: data e hora da recolha.
     *
     * @return data e hora da recolha
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Devolve: peso do artefacto no momento da recolha, em kg.
     *
     * @return peso do artefacto no momento da recolha, em kg
     */
    public double getPesoRecolhidoKg() {
        return pesoRecolhidoKg;
    }

    /**
     * Devolve: percentagem de bateria gasta.
     *
     * @return percentagem de bateria gasta
     */
    public double getEnergiaGasta() {
        return energiaGasta;
    }

    /**
     * Altera: percentagem de bateria gasta.
     *
     * @param energiaGasta novo valor
     */
    public void setEnergiaGasta(double energiaGasta) {
        this.energiaGasta = Validacao.entre(energiaGasta, 0, 100, "Energia gasta");
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " " + timestamp + " robô=" + robo.getId() + " artefacto=" + artefacto.getId()
                + " sala=" + sala.getId() + " peso=" + pesoRecolhidoKg + "kg energia=" + energiaGasta + "%";
    }
}
