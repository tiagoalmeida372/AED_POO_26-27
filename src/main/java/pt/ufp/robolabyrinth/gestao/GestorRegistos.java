package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.modelo.Artefacto;
import pt.ufp.robolabyrinth.modelo.RegistoMissao;

import java.time.LocalDateTime;
import java.util.List;

/** R3 g): pesquisas de registos de missão. */
public class GestorRegistos extends GestorEntidades<RegistoMissao> {

    /** Índice ordenado por timestamp. */
    private final IndiceOrdenado<LocalDateTime, RegistoMissao> porTimestamp =
            criarIndice("timestamp", RegistoMissao::getTimestamp);

    /** Índice ordenado por energia gasta. */
    private final IndiceOrdenado<Double, RegistoMissao> porEnergia =
            criarIndice("energia gasta", RegistoMissao::getEnergiaGasta);

    /** Cria um gestor vazio. */
    public GestorRegistos() { }

    /**
     * Lista tudo por ordem crescente de timestamp.
     *
     * @return lista ordenada
     */
    public List<RegistoMissao> listarPorTimestamp() {
        return porTimestamp.listar();
    }

    /**
     * Lista tudo por ordem crescente de energia gasta.
     *
     * @return lista ordenada
     */
    public List<RegistoMissao> listarPorEnergia() {
        return porEnergia.listar();
    }

    /**
     * R3 g): por hora de recolha e tipo de artefacto.
     *
     * @param timestampMin  timestamp mínimo, ou null
     * @param timestampMax  timestamp máximo, ou null
     * @param tipoArtefacto tipo de artefacto recolhido, ou null
     * @return registos por ordem temporal
     */
    public List<RegistoMissao> pesquisar(LocalDateTime timestampMin, LocalDateTime timestampMax,
            Class<? extends Artefacto> tipoArtefacto) {
        return filtrar(porTimestamp.intervalo(timestampMin, timestampMax),
                m -> Criterios.tipo(m.getArtefacto(), tipoArtefacto));
    }

    /**
     * R3 g): por custo de energia e peso recolhido.
     *
     * @param energiaMin energia gasta em %, mínimo, ou null
     * @param energiaMax energia gasta em %, máximo, ou null
     * @param pesoMin    peso recolhido em kg, mínimo, ou null
     * @param pesoMax    peso recolhido em kg, máximo, ou null
     * @return registos por ordem de energia
     */
    public List<RegistoMissao> pesquisarPorEnergia(Double energiaMin, Double energiaMax, Double pesoMin,
            Double pesoMax) {
        return filtrar(porEnergia.intervalo(energiaMin, energiaMax),
                m -> Criterios.entre(m.getPesoRecolhidoKg(), pesoMin, pesoMax));
    }
}
