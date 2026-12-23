package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.modelo.Sala;
import pt.ufp.robolabyrinth.modelo.TipoZona;

import java.time.LocalDate;
import java.util.List;

/** R3 e) e f): pesquisas de salas. */
public class GestorSalas extends GestorEntidades<Sala> {

    /** Índice ordenado por data de deteção. */
    private final IndiceOrdenado<LocalDate, Sala> porData =
            criarIndice("data de deteção", Sala::getDataDetecao);

    /** Índice ordenado por índice de perigo. */
    private final IndiceOrdenado<Double, Sala> porPerigo =
            criarIndice("índice de perigo", Sala::getIndicePerigo);

    /** Cria um gestor vazio. */
    public GestorSalas() { }

    /**
     * Lista tudo por ordem crescente de data de deteção.
     *
     * @return lista ordenada
     */
    public List<Sala> listarPorData() {
        return porData.listar();
    }

    /**
     * Lista tudo por ordem crescente de índice de perigo.
     *
     * @return lista ordenada
     */
    public List<Sala> listarPorPerigo() {
        return porPerigo.listar();
    }

    /**
     * R3 e): por zona, nível de segurança e data de deteção.
     *
     * @param zona         tipo de zona, ou null
     * @param segurancaMin nível de segurança mínimo, ou null
     * @param segurancaMax nível de segurança máximo, ou null
     * @param dataMin      data de deteção mínimo, ou null
     * @param dataMax      data de deteção máximo, ou null
     * @return salas por ordem de data
     */
    public List<Sala> pesquisar(TipoZona zona, Double segurancaMin, Double segurancaMax, LocalDate dataMin,
            LocalDate dataMax) {
        return filtrar(porData.intervalo(dataMin, dataMax), s -> Criterios.igual(s.getZona(), zona)
                && Criterios.entre(s.getNivelSeguranca(), segurancaMin, segurancaMax));
    }

    /**
     * R3 f): por parte do código, zona e índice de perigo ambiental.
     *
     * @param texto     parte do código, ou null
     * @param zona      tipo de zona, ou null
     * @param perigoMin índice de perigo mínimo, ou null
     * @param perigoMax índice de perigo máximo, ou null
     * @return salas por ordem de perigo
     */
    public List<Sala> pesquisarPorCodigo(String texto, TipoZona zona, Double perigoMin, Double perigoMax) {
        return filtrar(porPerigo.intervalo(perigoMin, perigoMax), s -> Criterios.igual(s.getZona(), zona)
                && Criterios.contem(s.getCodigo(), texto));
    }
}
