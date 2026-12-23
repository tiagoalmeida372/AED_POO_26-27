package pt.ufp.robolabyrinth.modelo;

/** Verificações usadas pelos construtores e setters, para nunca existirem entidades com dados inválidos. */
final class Validacao {

    /** Classe utilitária: não se criam objetos. */
    private Validacao() { }

    /**
     * Garante que um texto está preenchido.
     *
     * @param valor texto a verificar
     * @param campo nome do campo, para a mensagem de erro
     * @return o próprio texto
     * @throws IllegalArgumentException se for nulo ou vazio
     */
    static String texto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " é obrigatório");
        }
        return valor;
    }

    /**
     * Garante que um objeto não é nulo.
     *
     * @param <T>   tipo do objeto
     * @param valor objeto a verificar
     * @param campo nome do campo, para a mensagem de erro
     * @return o próprio objeto
     * @throws IllegalArgumentException se for nulo
     */
    static <T> T obrigatorio(T valor, String campo) {
        if (valor == null) {
            throw new IllegalArgumentException(campo + " é obrigatório");
        }
        return valor;
    }

    /**
     * Garante que um número está entre dois limites (inclusive).
     *
     * @param valor número a verificar
     * @param min   limite mínimo
     * @param max   limite máximo
     * @param campo nome do campo, para a mensagem de erro
     * @return o próprio número
     * @throws IllegalArgumentException se estiver fora dos limites
     */
    static double entre(double valor, double min, double max, String campo) {
        // A condição está negada para também rejeitar NaN.
        if (!(valor >= min && valor <= max)) {
            throw new IllegalArgumentException(campo + " fora dos limites [" + min + ", " + max + "]: " + valor);
        }
        return valor;
    }

    /**
     * Garante que um número não é negativo nem infinito.
     *
     * @param valor número a verificar
     * @param campo nome do campo, para a mensagem de erro
     * @return o próprio número
     */
    static double naoNegativo(double valor, String campo) {
        return entre(valor, 0, Double.MAX_VALUE, campo);
    }
}
