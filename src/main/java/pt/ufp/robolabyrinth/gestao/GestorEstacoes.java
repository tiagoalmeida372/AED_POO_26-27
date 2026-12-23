package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.modelo.EstacaoManutencao;
import pt.ufp.robolabyrinth.modelo.Sala;

import java.time.LocalDate;
import java.util.List;

/** Gestão e pesquisas de estações de manutenção. */
public class GestorEstacoes extends GestorEntidades<EstacaoManutencao> {

    /** Índice ordenado por data da última revisão. */
    private final IndiceOrdenado<LocalDate, EstacaoManutencao> porRevisao =
            criarIndice("data da última revisão", EstacaoManutencao::getDataUltimaRevisao);

    /** Cria um gestor vazio. */
    public GestorEstacoes() { }

    /**
     * Lista tudo por ordem crescente de data da última revisão.
     *
     * @return lista ordenada
     */
    public List<EstacaoManutencao> listarPorRevisao() {
        return porRevisao.listar();
    }

    /**
     * Por data da última revisão e sala.
     *
     * @param revisaoMin data de revisão mínimo, ou null
     * @param revisaoMax data de revisão máximo, ou null
     * @param sala       sala onde está, ou null
     * @return estações por ordem de revisão
     */
    public List<EstacaoManutencao> pesquisar(LocalDate revisaoMin, LocalDate revisaoMax, Sala sala) {
        return filtrar(porRevisao.intervalo(revisaoMin, revisaoMax), e -> Criterios.igual(e.getSala(), sala));
    }
}
