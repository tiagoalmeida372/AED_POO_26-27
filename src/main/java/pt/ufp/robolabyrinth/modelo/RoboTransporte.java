package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Robô que recolhe e transporta artefactos, até uma capacidade máxima.
 */
public class RoboTransporte extends Robo {

    /** Capacidade máxima de carga em kg. */
    private double capacidadeKg;

    /** Artefactos que o robô leva neste momento. */
    private final List<Artefacto> carga = new ArrayList<>();

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id                identificador único
     * @param nome              nome do robô
     * @param modelo            modelo do robô
     * @param bateria           percentagem de bateria, de 0 a 100
     * @param dataVersaoSistema data da versão do sistema
     * @param estado            estado operacional
     * @param salaAtual         sala onde o robô está, ou null se for desconhecida
     * @param capacidadeKg      capacidade máxima de carga em kg
     */
    public RoboTransporte(String id, String nome, String modelo, double bateria, LocalDate dataVersaoSistema,
            EstadoRobo estado, Sala salaAtual, double capacidadeKg) {
        super(id, nome, modelo, bateria, dataVersaoSistema, estado, salaAtual);
        this.capacidadeKg = Validacao.naoNegativo(capacidadeKg, "Capacidade");
    }

    /**
     * Devolve: capacidade máxima de carga em kg.
     *
     * @return capacidade máxima de carga em kg
     */
    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    /**
     * Altera: capacidade máxima de carga em kg.
     *
     * @param capacidadeKg novo valor
     */
    public void setCapacidadeKg(double capacidadeKg) {
        this.capacidadeKg = Validacao.naoNegativo(capacidadeKg, "Capacidade");
    }

    /**
     * Artefactos transportados.
     *
     * @return lista só de leitura
     */
    public List<Artefacto> getCarga() {
        return Collections.unmodifiableList(carga);
    }

    /**
     * Soma do peso dos artefactos transportados.
     *
     * @return peso em kg
     */
    public double getPesoCarga() {
        double total = 0;
        for (Artefacto a : carga) {
            total += a.getPesoKg();
        }
        return total;
    }

    /**
     * Indica se o artefacto ainda cabe no robô.
     *
     * @param artefacto artefacto a carregar
     * @return true se couber
     */
    public boolean podeCarregar(Artefacto artefacto) {
        return getPesoCarga() + artefacto.getPesoKg() <= capacidadeKg;
    }

    /**
     * Carrega um artefacto.
     *
     * @param artefacto artefacto a carregar
     * @throws IllegalStateException se já estiver carregado ou exceder a capacidade
     */
    public void carregar(Artefacto artefacto) {
        Validacao.obrigatorio(artefacto, "Artefacto");
        if (carga.contains(artefacto) || !podeCarregar(artefacto)) {
            throw new IllegalStateException("Não é possível carregar " + artefacto.getId() + " em " + getId());
        }
        carga.add(artefacto);
    }

    /**
     * Descarrega um artefacto.
     *
     * @param artefacto artefacto a descarregar
     * @return true se o robô o transportava
     */
    public boolean descarregar(Artefacto artefacto) {
        return carga.remove(artefacto);
    }

    /**
     * {@inheritDoc}
     * Um robô de transporte gasta 0,1% por metro, mais 0,001% por cada kg que leva.
     */
    @Override
    public double calcularConsumo(double metros) {
        return Validacao.naoNegativo(metros, "Distância") * (0.1 + 0.001 * getPesoCarga());
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " carga=" + getPesoCarga() + "/" + capacidadeKg + "kg";
    }
}
