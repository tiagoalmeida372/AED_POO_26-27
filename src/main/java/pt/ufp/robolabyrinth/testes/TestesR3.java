package pt.ufp.robolabyrinth.testes;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.gestao.BaseDados;
import pt.ufp.robolabyrinth.modelo.Artefacto;
import pt.ufp.robolabyrinth.modelo.CristalEnergetico;
import pt.ufp.robolabyrinth.modelo.Entidade;
import pt.ufp.robolabyrinth.modelo.EstadoRobo;
import pt.ufp.robolabyrinth.modelo.MaterialRadioativo;
import pt.ufp.robolabyrinth.modelo.ReliquiaTecnologica;
import pt.ufp.robolabyrinth.modelo.RoboExplorador;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;
import pt.ufp.robolabyrinth.modelo.TipoZona;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Random;
import java.util.TreeSet;

import static pt.ufp.robolabyrinth.testes.Verificador.ids;
import static pt.ufp.robolabyrinth.testes.Verificador.igual;
import static pt.ufp.robolabyrinth.testes.Verificador.titulo;

/** Testes do R3: árvore Red-Black e pesquisas a) a g). */
final class TestesR3 {

    /** Classe de testes: não se criam objetos. */
    private TestesR3() { }

    /** Corre todos os testes do R3. */
    static void executar() {
        testeIndice();
        testeRobos();
        testeArtefactos();
        testeSalasEstacoes();
        testeRegistos();
        testeAleatorio();
    }

    /**
     * Compara os IDs, por ordem, com os esperados.
     *
     * @param descricao o que se está a testar
     * @param esperado  IDs separados por vírgula e espaço
     * @param obtido    resultado da pesquisa
     */
    private static void pesquisa(String descricao, String esperado, Collection<? extends Entidade> obtido) {
        igual(descricao, "[" + esperado + "]", ids(obtido).toString());
    }

    /** Operações diretas na árvore, incluindo valores repetidos. */
    static void testeIndice() {
        titulo("R3: operações da Red-Black");
        IndiceOrdenado<Double, Artefacto> arvore = new IndiceOrdenado<>("peso", Artefacto::getPesoKg);
        pesquisa("Intervalo numa árvore vazia", "", arvore.intervalo(0.0, 10.0));
        arvore.inserir(new ReliquiaTecnologica("B", "Peça", 10, 1, 1, null, 1900));
        arvore.inserir(new ReliquiaTecnologica("A", "Peça", 10, 1, 1, null, 1900));
        arvore.inserir(new ReliquiaTecnologica("C", "Peça", 3, 1, 1, null, 1900));
        pesquisa("Listar por ordem, com dois pesos iguais", "C, A, B", arvore.listar());
        pesquisa("Intervalo [10, 10] apanha os dois", "A, B", arvore.intervalo(10.0, 10.0));
        pesquisa("Intervalo ao contrário", "", arvore.intervalo(10.0, 3.0));
        igual("Editar", true, arvore.editar("A", a -> a.setPesoKg(1)));
        pesquisa("Depois de editar, A muda de lugar", "A, C, B", arvore.listar());
        igual("Remover", "C", arvore.remover("C").getId());
        pesquisa("Depois de remover", "A, B", arvore.listar());
    }

    /** R3 a) e b). */
    static void testeRobos() {
        titulo("R3 a) e b): robôs");
        BaseDados bd = DadosTeste.criar();
        pesquisa("Por ordem de bateria", "R3, R1, R2, R4", bd.getRobos().listarPorBateria());
        pesquisa("Por ordem de versão", "R3, R1, R2, R4", bd.getRobos().listarPorVersao());
        pesquisa("a) Bateria entre 20 e 60", "R1, R2",
                bd.getRobos().pesquisar(null, 20.0, 60.0, null, null));
        pesquisa("a) Exploradores com bateria entre 20 e 60", "R1",
                bd.getRobos().pesquisar(RoboExplorador.class, 20.0, 60.0, null, null));
        pesquisa("a) Transportes com versão a partir de julho", "R4",
                bd.getRobos().pesquisar(RoboTransporte.class, null, null, LocalDate.of(2026, 7, 1), null));
        pesquisa("a) Só por data de versão, até março de 2026", "R3, R1",
                bd.getRobos().pesquisarPorVersao(null, LocalDate.of(2026, 3, 31)));
        pesquisa("b) Nome com \"mula\"", "R2, R4", bd.getRobos().pesquisarPorTexto("mula", null, null));
        pesquisa("b) Nome com \"mula\" e modelo TR-900", "R4",
                bd.getRobos().pesquisarPorTexto("mula", "TR-900", null));
        pesquisa("b) A carregar", "R3", bd.getRobos().pesquisarPorTexto(null, null, EstadoRobo.A_CARREGAR));
        pesquisa("g) Capacidade a partir de 200 kg", "R4", bd.getRobos().pesquisarPorCapacidade(200.0, null));
    }

    /** R3 c) e d). */
    static void testeArtefactos() {
        titulo("R3 c) e d): artefactos");
        BaseDados bd = DadosTeste.criar();
        pesquisa("Por ordem de valor", "A1, A3, A2, A5, A4", bd.getArtefactos().listarPorValor());
        pesquisa("Por ordem de peso", "A2, A3, A1, A4, A5", bd.getArtefactos().listarPorPeso());
        pesquisa("Por ordem de perigo", "A1, A5, A2, A3, A4", bd.getArtefactos().listarPorPerigo());
        pesquisa("c) Todos (polimórfica)", "A1, A3, A2, A5, A4",
                bd.getArtefactos().pesquisar(null, null, null, null, null, null, null));
        pesquisa("c) Cristais com perigo de 4 a 10", "A3",
                bd.getArtefactos().pesquisar(CristalEnergetico.class, 4.0, 10.0, null, null, null, null));
        pesquisa("c) Peso de 5 a 50 e valor de 80 a 100", "A2, A4",
                bd.getArtefactos().pesquisar(null, null, null, 5.0, 50.0, 80.0, 100.0));
        pesquisa("c) Só por peso, de 8 a 40", "A3, A1, A4", bd.getArtefactos().pesquisarPorPeso(8.0, 40.0));
        pesquisa("c) Só por perigo, a partir de 5", "A3, A4", bd.getArtefactos().pesquisarPorPerigo(5.0, null));
        pesquisa("d) Descrição com \"antigo\"", "A1, A5",
                bd.getArtefactos().pesquisarPorDescricao("antigo", null, null));
        pesquisa("d) Relíquias \"antigo\" com valor mínimo 80", "A5",
                bd.getArtefactos().pesquisarPorDescricao("ANTIGO", ReliquiaTecnologica.class, 80.0));
    }

    /** R3 e) e f), e estações. */
    static void testeSalasEstacoes() {
        titulo("R3 e) e f): salas e estações");
        BaseDados bd = DadosTeste.criar();
        pesquisa("Por ordem de data", "S1, S2, S3, S4", bd.getSalas().listarPorData());
        pesquisa("Por ordem de perigo", "S1, S2, S3, S4", bd.getSalas().listarPorPerigo());
        pesquisa("e) Laboratórios", "S2, S3",
                bd.getSalas().pesquisar(TipoZona.LABORATORIO, null, null, null, null));
        pesquisa("e) Segurança 5 detetadas a partir de junho", "S4",
                bd.getSalas().pesquisar(null, 5.0, 5.0, LocalDate.of(2026, 6, 1), null));
        pesquisa("f) Código com \"-01\"", "S1, S2, S4",
                bd.getSalas().pesquisarPorCodigo("-01", null, null, null));
        pesquisa("f) Código \"lab\", laboratório, perigo mínimo 5", "S3",
                bd.getSalas().pesquisarPorCodigo("lab", TipoZona.LABORATORIO, 5.0, null));
        pesquisa("Estações por ordem de revisão", "E1, E2", bd.getEstacoes().listarPorRevisao());
        pesquisa("Estações revistas a partir de junho", "E2",
                bd.getEstacoes().pesquisar(LocalDate.of(2026, 6, 1), null, null));
    }

    /** R3 g). */
    static void testeRegistos() {
        titulo("R3 g): registos de missão");
        BaseDados bd = DadosTeste.criar();
        pesquisa("Por ordem temporal", "M1, M2, M3", bd.getRegistos().listarPorTimestamp());
        pesquisa("Por ordem de energia", "M2, M1, M3", bd.getRegistos().listarPorEnergia());
        pesquisa("g) Recolhas de 1 de outubro", "M1, M2", bd.getRegistos().pesquisar(
                LocalDateTime.of(2026, 10, 1, 0, 0), LocalDateTime.of(2026, 10, 1, 23, 59), null));
        pesquisa("g) Recolhas de material radioativo", "M3",
                bd.getRegistos().pesquisar(null, null, MaterialRadioativo.class));
        pesquisa("g) Energia até 5% e pelo menos 10 kg", "M1",
                bd.getRegistos().pesquisarPorEnergia(null, 5.0, 10.0, null));
    }

    /** Compara a árvore com uma procura simples, uma a uma, em 2000 artefactos sempre iguais (semente fixa). */
    static void testeAleatorio() {
        titulo("R3: 2000 artefactos aleatórios");
        BaseDados bd = DadosTeste.vazia();
        Random random = new Random(42);
        for (int i = 0; i < 2000; i++) {
            // Pesos inteiros de 0 a 99, para haver muitos repetidos.
            bd.inserirArtefacto(new ReliquiaTecnologica("A" + i, "Peça " + i, random.nextInt(100),
                    random.nextInt(101), random.nextInt(11), null, 1900));
        }
        for (int i = 0; i < 1000; i++) {
            String id = "A" + random.nextInt(2000);
            double peso = random.nextInt(100);
            bd.editarArtefacto(id, a -> a.setPesoKg(peso));
        }
        int diferencas = 0;
        for (int i = 0; i < 200; i++) {
            double min = random.nextInt(100);
            double max = min + random.nextInt(30);
            TreeSet<String> esperado = new TreeSet<>();
            for (Artefacto a : bd.getArtefactos().listar()) {
                if (a.getPesoKg() >= min && a.getPesoKg() <= max) {
                    esperado.add(a.getId());
                }
            }
            if (!esperado.equals(new TreeSet<>(ids(bd.getArtefactos().pesquisarPorPeso(min, max))))) {
                diferencas++;
            }
        }
        igual("Diferenças em 200 pesquisas por intervalo", 0, diferencas);
        igual("Problemas de consistência após 1000 edições", 0, bd.validarConsistencia().size());
    }
}
