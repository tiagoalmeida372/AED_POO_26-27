package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDate;

/**
 * Parte comum a todos os robôs. É abstrata: só existem robôs de um tipo concreto.
 */
public abstract class Robo extends Entidade {

    /** Nome do robô. */
    private String nome;

    /** Modelo do robô. */
    private String modelo;

    /** Percentagem de bateria, de 0 a 100. */
    private double bateria;

    /** Data da versão do sistema. */
    private LocalDate dataVersaoSistema;

    /** Estado operacional. */
    private EstadoRobo estado;

    /** Sala onde o robô está, ou null se for desconhecida. */
    private Sala salaAtual;

    /**
     * Cria a parte comum com todos os seus atributos.
     *
     * @param id                identificador único
     * @param nome              nome do robô
     * @param modelo            modelo do robô
     * @param bateria           percentagem de bateria, de 0 a 100
     * @param dataVersaoSistema data da versão do sistema
     * @param estado            estado operacional
     * @param salaAtual         sala onde o robô está, ou null se for desconhecida
     */
    protected Robo(String id, String nome, String modelo, double bateria, LocalDate dataVersaoSistema,
            EstadoRobo estado, Sala salaAtual) {
        super(id);
        this.nome = Validacao.texto(nome, "Nome");
        this.modelo = Validacao.texto(modelo, "Modelo");
        this.bateria = Validacao.entre(bateria, 0, 100, "Bateria");
        this.dataVersaoSistema = Validacao.obrigatorio(dataVersaoSistema, "Data da versão");
        this.estado = Validacao.obrigatorio(estado, "Estado");
        this.salaAtual = salaAtual;
    }

    /**
     * Devolve: nome do robô.
     *
     * @return nome do robô
     */
    public String getNome() {
        return nome;
    }

    /**
     * Altera: nome do robô.
     *
     * @param nome novo valor
     */
    public void setNome(String nome) {
        this.nome = Validacao.texto(nome, "Nome");
    }

    /**
     * Devolve: modelo do robô.
     *
     * @return modelo do robô
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Altera: modelo do robô.
     *
     * @param modelo novo valor
     */
    public void setModelo(String modelo) {
        this.modelo = Validacao.texto(modelo, "Modelo");
    }

    /**
     * Devolve: percentagem de bateria, de 0 a 100.
     *
     * @return percentagem de bateria, de 0 a 100
     */
    public double getBateria() {
        return bateria;
    }

    /**
     * Altera: percentagem de bateria, de 0 a 100.
     *
     * @param bateria novo valor
     */
    public void setBateria(double bateria) {
        this.bateria = Validacao.entre(bateria, 0, 100, "Bateria");
    }

    /**
     * Devolve: data da versão do sistema.
     *
     * @return data da versão do sistema
     */
    public LocalDate getDataVersaoSistema() {
        return dataVersaoSistema;
    }

    /**
     * Altera: data da versão do sistema.
     *
     * @param dataVersaoSistema novo valor
     */
    public void setDataVersaoSistema(LocalDate dataVersaoSistema) {
        this.dataVersaoSistema = Validacao.obrigatorio(dataVersaoSistema, "Data da versão");
    }

    /**
     * Devolve: estado operacional.
     *
     * @return estado operacional
     */
    public EstadoRobo getEstado() {
        return estado;
    }

    /**
     * Altera: estado operacional.
     *
     * @param estado novo valor
     */
    public void setEstado(EstadoRobo estado) {
        this.estado = Validacao.obrigatorio(estado, "Estado");
    }

    /**
     * Devolve: sala onde o robô está, ou null se for desconhecida.
     *
     * @return sala onde o robô está, ou null se for desconhecida
     */
    public Sala getSalaAtual() {
        return salaAtual;
    }

    /**
     * Altera: sala onde o robô está, ou null se for desconhecida.
     *
     * @param salaAtual novo valor
     */
    public void setSalaAtual(Sala salaAtual) {
        this.salaAtual = salaAtual;
    }

    /**
     * Bateria gasta ao percorrer uma distância. Cada tipo de robô calcula à sua maneira (polimorfismo).
     *
     * @param metros distância em metros
     * @return percentagem de bateria gasta
     */
    public abstract double calcularConsumo(double metros);

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " " + nome + " modelo=" + modelo + " bateria=" + bateria + "% versão="
                + dataVersaoSistema + " estado=" + estado
                + " sala=" + (salaAtual == null ? "-" : salaAtual.getId());
    }
}
