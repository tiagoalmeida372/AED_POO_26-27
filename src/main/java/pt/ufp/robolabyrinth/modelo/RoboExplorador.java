package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDate;

/**
 * Robô leve que explora salas. Não transporta carga.
 */
public class RoboExplorador extends Robo {

    /** Alcance do sensor em metros. */
    private double alcanceSensor;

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
     * @param alcanceSensor     alcance do sensor em metros
     */
    public RoboExplorador(String id, String nome, String modelo, double bateria, LocalDate dataVersaoSistema,
            EstadoRobo estado, Sala salaAtual, double alcanceSensor) {
        super(id, nome, modelo, bateria, dataVersaoSistema, estado, salaAtual);
        this.alcanceSensor = Validacao.naoNegativo(alcanceSensor, "Alcance do sensor");
    }

    /**
     * Devolve: alcance do sensor em metros.
     *
     * @return alcance do sensor em metros
     */
    public double getAlcanceSensor() {
        return alcanceSensor;
    }

    /**
     * Altera: alcance do sensor em metros.
     *
     * @param alcanceSensor novo valor
     */
    public void setAlcanceSensor(double alcanceSensor) {
        this.alcanceSensor = Validacao.naoNegativo(alcanceSensor, "Alcance do sensor");
    }

    /**
     * {@inheritDoc}
     * Um explorador gasta 0,05% por metro.
     */
    @Override
    public double calcularConsumo(double metros) {
        return Validacao.naoNegativo(metros, "Distância") * 0.05;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " sensor=" + alcanceSensor + "m";
    }
}
