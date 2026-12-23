package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.modelo.EstadoRobo;
import pt.ufp.robolabyrinth.modelo.Robo;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;

import java.time.LocalDate;
import java.util.List;

/** R3 a) e b): pesquisas de robôs. */
public class GestorRobos extends GestorEntidades<Robo> {

    /** Índice ordenado por bateria. */
    private final IndiceOrdenado<Double, Robo> porBateria = criarIndice("bateria", Robo::getBateria);

    /** Índice ordenado por data de versão. */
    private final IndiceOrdenado<LocalDate, Robo> porVersao =
            criarIndice("data de versão", Robo::getDataVersaoSistema);

    /** Cria um gestor vazio. */
    public GestorRobos() { }

    /**
     * Lista tudo por ordem crescente de bateria.
     *
     * @return lista ordenada
     */
    public List<Robo> listarPorBateria() {
        return porBateria.listar();
    }

    /**
     * Lista tudo por ordem crescente de data de versão.
     *
     * @return lista ordenada
     */
    public List<Robo> listarPorVersao() {
        return porVersao.listar();
    }

    /**
     * R3 a): por tipo, intervalo de bateria e intervalo de data de versão.
     *
     * @param tipo       tipo de robô, ou null
     * @param bateriaMin bateria mínimo, ou null
     * @param bateriaMax bateria máximo, ou null
     * @param versaoMin  data de versão mínimo, ou null
     * @param versaoMax  data de versão máximo, ou null
     * @return robôs por ordem de bateria
     */
    public List<Robo> pesquisar(Class<? extends Robo> tipo, Double bateriaMin, Double bateriaMax,
            LocalDate versaoMin, LocalDate versaoMax) {
        return filtrar(porBateria.intervalo(bateriaMin, bateriaMax), r -> Criterios.tipo(r, tipo)
                && Criterios.entre(r.getDataVersaoSistema(), versaoMin, versaoMax));
    }

    /**
     * R3 a): por intervalo de data de versão do sistema.
     *
     * @param versaoMin data de versão mínimo, ou null
     * @param versaoMax data de versão máximo, ou null
     * @return robôs por ordem de data
     */
    public List<Robo> pesquisarPorVersao(LocalDate versaoMin, LocalDate versaoMax) {
        return porVersao.intervalo(versaoMin, versaoMax);
    }

    /**
     * R3 b): por parte do nome ou do ID, modelo e estado.
     *
     * @param texto  parte do nome ou do ID, ou null
     * @param modelo modelo exato, ou null
     * @param estado estado operacional, ou null
     * @return robôs por ordem de bateria
     */
    public List<Robo> pesquisarPorTexto(String texto, String modelo, EstadoRobo estado) {
        return filtrar(porBateria.listar(), r ->
                (Criterios.contem(r.getNome(), texto) || Criterios.contem(r.getId(), texto))
                && Criterios.igual(r.getModelo(), modelo) && Criterios.igual(r.getEstado(), estado));
    }

    /**
     * R3 g): robôs de transporte por intervalo de capacidade de carga.
     *
     * @param capacidadeMin capacidade em kg, mínimo, ou null
     * @param capacidadeMax capacidade em kg, máximo, ou null
     * @return robôs de transporte por ordem de bateria
     */
    public List<Robo> pesquisarPorCapacidade(Double capacidadeMin, Double capacidadeMax) {
        return filtrar(porBateria.listar(), r -> r instanceof RoboTransporte
                && Criterios.entre(((RoboTransporte) r).getCapacidadeKg(), capacidadeMin, capacidadeMax));
    }
}
