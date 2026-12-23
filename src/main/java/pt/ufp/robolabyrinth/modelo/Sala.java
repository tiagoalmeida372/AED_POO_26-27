package pt.ufp.robolabyrinth.modelo;

import java.time.LocalDate;

/**
 * Sala do labirinto. As ligações entre salas só entram na Fase 2 (grafo).
 */
public class Sala extends Entidade {

    /** Código da sala (ex.: "LAB-01"). */
    private String codigo;

    /** Tipo de zona. */
    private TipoZona zona;

    /** Nível de segurança, de 1 a 5. */
    private double nivelSeguranca;

    /** Índice de perigo ambiental, de 0 a 10. */
    private double indicePerigo;

    /** Data em que a sala foi detetada. */
    private LocalDate dataDetecao;

    /**
     * Cria a entidade com todos os seus atributos.
     *
     * @param id             identificador único
     * @param codigo         código da sala (ex.: "LAB-01")
     * @param zona           tipo de zona
     * @param nivelSeguranca nível de segurança, de 1 a 5
     * @param indicePerigo   índice de perigo ambiental, de 0 a 10
     * @param dataDetecao    data em que a sala foi detetada
     */
    public Sala(String id, String codigo, TipoZona zona, double nivelSeguranca,
            double indicePerigo, LocalDate dataDetecao) {
        super(id);
        this.codigo = Validacao.texto(codigo, "Código");
        this.zona = Validacao.obrigatorio(zona, "Zona");
        this.nivelSeguranca = Validacao.entre(nivelSeguranca, 1, 5, "Nível de segurança");
        this.indicePerigo = Validacao.entre(indicePerigo, 0, 10, "Índice de perigo");
        this.dataDetecao = Validacao.obrigatorio(dataDetecao, "Data de deteção");
    }

    /**
     * Devolve: código da sala (ex.: "LAB-01").
     *
     * @return código da sala (ex.: "LAB-01")
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Altera: código da sala (ex.: "LAB-01").
     *
     * @param codigo novo valor
     */
    public void setCodigo(String codigo) {
        this.codigo = Validacao.texto(codigo, "Código");
    }

    /**
     * Devolve: tipo de zona.
     *
     * @return tipo de zona
     */
    public TipoZona getZona() {
        return zona;
    }

    /**
     * Altera: tipo de zona.
     *
     * @param zona novo valor
     */
    public void setZona(TipoZona zona) {
        this.zona = Validacao.obrigatorio(zona, "Zona");
    }

    /**
     * Devolve: nível de segurança, de 1 a 5.
     *
     * @return nível de segurança, de 1 a 5
     */
    public double getNivelSeguranca() {
        return nivelSeguranca;
    }

    /**
     * Altera: nível de segurança, de 1 a 5.
     *
     * @param nivelSeguranca novo valor
     */
    public void setNivelSeguranca(double nivelSeguranca) {
        this.nivelSeguranca = Validacao.entre(nivelSeguranca, 1, 5, "Nível de segurança");
    }

    /**
     * Devolve: índice de perigo ambiental, de 0 a 10.
     *
     * @return índice de perigo ambiental, de 0 a 10
     */
    public double getIndicePerigo() {
        return indicePerigo;
    }

    /**
     * Altera: índice de perigo ambiental, de 0 a 10.
     *
     * @param indicePerigo novo valor
     */
    public void setIndicePerigo(double indicePerigo) {
        this.indicePerigo = Validacao.entre(indicePerigo, 0, 10, "Índice de perigo");
    }

    /**
     * Devolve: data em que a sala foi detetada.
     *
     * @return data em que a sala foi detetada
     */
    public LocalDate getDataDetecao() {
        return dataDetecao;
    }

    /**
     * Altera: data em que a sala foi detetada.
     *
     * @param dataDetecao novo valor
     */
    public void setDataDetecao(LocalDate dataDetecao) {
        this.dataDetecao = Validacao.obrigatorio(dataDetecao, "Data de deteção");
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return super.toString() + " " + codigo + " zona=" + zona + " segurança=" + nivelSeguranca
                + " perigo=" + indicePerigo + " detetada=" + dataDetecao;
    }
}
