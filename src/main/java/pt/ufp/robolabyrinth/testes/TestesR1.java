package pt.ufp.robolabyrinth.testes;

import pt.ufp.robolabyrinth.gestao.BaseDados;
import pt.ufp.robolabyrinth.modelo.Artefacto;
import pt.ufp.robolabyrinth.modelo.Robo;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;

import static pt.ufp.robolabyrinth.testes.Verificador.igual;
import static pt.ufp.robolabyrinth.testes.Verificador.recusa;
import static pt.ufp.robolabyrinth.testes.Verificador.titulo;

/** Testes do R1: modelo de classes, herança e polimorfismo. */
final class TestesR1 {

    /** Classe de testes: não se criam objetos. */
    private TestesR1() { }

    /** Corre todos os testes do R1. */
    static void executar() {
        testePolimorfismo();
        testeCarga();
        testeValidacao();
    }

    /** O mesmo método dá resultados diferentes conforme o tipo concreto. */
    static void testePolimorfismo() {
        titulo("R1: polimorfismo");
        BaseDados bd = DadosTeste.criar();
        Robo explorador = bd.getRobos().obter("R1");
        Robo transporte = bd.getRobos().obter("R4"); // leva 40 kg
        igual("Tipo do R1", "RoboExplorador", explorador.getTipo());
        igual("Consumo do explorador em 100 m", 5.0, arredondar(explorador.calcularConsumo(100)));
        igual("Consumo do transporte com 40 kg em 100 m", 14.0, arredondar(transporte.calcularConsumo(100)));
        String[] ids = {"A1", "A2", "A4"};
        double[] impactos = {12, 25, 74};
        for (int i = 0; i < ids.length; i++) {
            Artefacto a = bd.getArtefactos().obter(ids[i]);
            igual("Impacto de " + a.getTipo(), impactos[i], arredondar(a.calcularImpactoOperacional()));
        }
    }

    /** Um robô de transporte respeita a capacidade. */
    static void testeCarga() {
        titulo("R1: carga");
        BaseDados bd = DadosTeste.criar();
        RoboTransporte r2 = (RoboTransporte) bd.getRobos().obter("R2");
        igual("Peso da carga do R2", 17.0, r2.getPesoCarga());
        recusa("Recusa exceder a capacidade", () -> r2.carregar(bd.getArtefactos().obter("A5")));
        igual("A carga não mudou", 17.0, r2.getPesoCarga());
    }

    /** Dados inválidos são recusados. */
    static void testeValidacao() {
        titulo("R1: validação");
        Robo r1 = DadosTeste.criar().getRobos().obter("R1");
        recusa("Recusa bateria de 120%", () -> r1.setBateria(120));
        recusa("Recusa bateria NaN", () -> r1.setBateria(Double.NaN));
        recusa("Recusa nome vazio", () -> r1.setNome(" "));
        igual("A bateria não mudou", 50.0, r1.getBateria());
    }

    /**
     * Arredonda a 6 casas, para comparar números decimais.
     *
     * @param valor valor a arredondar
     * @return valor arredondado
     */
    private static double arredondar(double valor) {
        return Math.round(valor * 1e6) / 1e6;
    }
}
