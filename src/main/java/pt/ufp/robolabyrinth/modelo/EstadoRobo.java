package pt.ufp.robolabyrinth.modelo;

/** Estado operacional de um robô. */
public enum EstadoRobo {
    /** Pronto a trabalhar. */
    OPERACIONAL,
    /** A carregar bateria. */
    A_CARREGAR,
    /** Em manutenção. */
    EM_MANUTENCAO,
    /** Avariado. */
    AVARIADO
}
