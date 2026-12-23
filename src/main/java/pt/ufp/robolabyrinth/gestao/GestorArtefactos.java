package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.modelo.Artefacto;

import java.util.List;

/** R3 c) e d): pesquisas de artefactos. */
public class GestorArtefactos extends GestorEntidades<Artefacto> {

    /** Índice ordenado por valor científico. */
    private final IndiceOrdenado<Double, Artefacto> porValor =
            criarIndice("valor científico", Artefacto::getValorCientifico);

    /** Índice ordenado por peso. */
    private final IndiceOrdenado<Double, Artefacto> porPeso = criarIndice("peso", Artefacto::getPesoKg);

    /** Índice ordenado por nível de perigo. */
    private final IndiceOrdenado<Double, Artefacto> porPerigo =
            criarIndice("nível de perigo", Artefacto::getNivelPerigo);

    /** Cria um gestor vazio. */
    public GestorArtefactos() { }

    /**
     * Lista tudo por ordem crescente de valor científico.
     *
     * @return lista ordenada
     */
    public List<Artefacto> listarPorValor() {
        return porValor.listar();
    }

    /**
     * Lista tudo por ordem crescente de peso.
     *
     * @return lista ordenada
     */
    public List<Artefacto> listarPorPeso() {
        return porPeso.listar();
    }

    /**
     * Lista tudo por ordem crescente de nível de perigo.
     *
     * @return lista ordenada
     */
    public List<Artefacto> listarPorPerigo() {
        return porPerigo.listar();
    }

    /**
     * R3 c): pesquisa polimórfica por tipo, perigo, peso e valor científico.
     *
     * @param tipo      tipo de artefacto, ou null
     * @param perigoMin perigo mínimo, ou null
     * @param perigoMax perigo máximo, ou null
     * @param pesoMin   peso em kg, mínimo, ou null
     * @param pesoMax   peso em kg, máximo, ou null
     * @param valorMin  valor científico mínimo, ou null
     * @param valorMax  valor científico máximo, ou null
     * @return artefactos por ordem de valor científico
     */
    public List<Artefacto> pesquisar(Class<? extends Artefacto> tipo, Double perigoMin, Double perigoMax,
            Double pesoMin, Double pesoMax, Double valorMin, Double valorMax) {
        return filtrar(porValor.intervalo(valorMin, valorMax), a -> Criterios.tipo(a, tipo)
                && Criterios.entre(a.getNivelPerigo(), perigoMin, perigoMax)
                && Criterios.entre(a.getPesoKg(), pesoMin, pesoMax));
    }

    /**
     * R3 c): só por intervalo de peso.
     *
     * @param pesoMin peso em kg, mínimo, ou null
     * @param pesoMax peso em kg, máximo, ou null
     * @return artefactos por ordem de peso
     */
    public List<Artefacto> pesquisarPorPeso(Double pesoMin, Double pesoMax) {
        return porPeso.intervalo(pesoMin, pesoMax);
    }

    /**
     * R3 c): só por intervalo de perigo.
     *
     * @param perigoMin perigo mínimo, ou null
     * @param perigoMax perigo máximo, ou null
     * @return artefactos por ordem de perigo
     */
    public List<Artefacto> pesquisarPorPerigo(Double perigoMin, Double perigoMax) {
        return porPerigo.intervalo(perigoMin, perigoMax);
    }

    /**
     * R3 d): por parte da descrição, subtipo e valor científico mínimo.
     *
     * @param texto    parte da descrição, ou null
     * @param tipo     subtipo de artefacto, ou null
     * @param valorMin valor científico mínimo, ou null
     * @return artefactos por ordem de valor científico
     */
    public List<Artefacto> pesquisarPorDescricao(String texto, Class<? extends Artefacto> tipo,
            Double valorMin) {
        return filtrar(porValor.intervalo(valorMin, null), a -> Criterios.tipo(a, tipo)
                && Criterios.contem(a.getDescricao(), texto));
    }
}
