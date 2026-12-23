package pt.ufp.robolabyrinth.testes;

import pt.ufp.robolabyrinth.gestao.BaseDados;
import pt.ufp.robolabyrinth.modelo.EstadoRobo;
import pt.ufp.robolabyrinth.modelo.RoboExplorador;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;
import pt.ufp.robolabyrinth.modelo.Sala;
import pt.ufp.robolabyrinth.modelo.TipoZona;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static pt.ufp.robolabyrinth.testes.Verificador.ids;
import static pt.ufp.robolabyrinth.testes.Verificador.igual;
import static pt.ufp.robolabyrinth.testes.Verificador.recusa;
import static pt.ufp.robolabyrinth.testes.Verificador.titulo;

/** Testes do R4: consistência entre estruturas e arquivo. */
final class TestesR4 {

    /** Classe de testes: não se criam objetos. */
    private TestesR4() { }

    /** Corre todos os testes do R4. */
    static void executar() {
        testeEditar();
        testeDetetaErro();
        testeRemoverRobo();
        testeRemoverArtefacto();
        testeRemoverSala();
        testeRecolha();
    }

    /**
     * Confirma que não há problemas de consistência.
     *
     * @param bd base de dados a verificar
     */
    private static void consistente(BaseDados bd) {
        igual("Problemas de consistência", "[]", bd.validarConsistencia().toString());
    }

    /** Editar muda a mesma entidade em todas as estruturas. */
    static void testeEditar() {
        titulo("R4: editar");
        BaseDados bd = DadosTeste.criar();
        consistente(bd);
        bd.editarRobo("R1", r -> r.setBateria(99));
        igual("Ordem por bateria depois de editar", "[R3, R2, R4, R1]",
                ids(bd.getRobos().listarPorBateria()).toString());
        igual("É o mesmo objeto na tabela e na árvore", true,
                bd.getRobos().obter("R1") == bd.getRobos().pesquisar(null, 99.0, 99.0, null, null).get(0));
        recusa("Edição inválida é recusada", () -> bd.editarRobo("R1", r -> r.setBateria(-1)));
        igual("O robô continua lá, com o valor anterior", 99.0, bd.getRobos().obter("R1").getBateria());
        consistente(bd);
    }

    /** Alterar um objeto sem passar pela base de dados é detetado e corrige-se com uma edição. */
    static void testeDetetaErro() {
        titulo("R4: deteção de inconsistências");
        BaseDados bd = DadosTeste.criar();
        bd.getRobos().obter("R1").setBateria(1);
        igual("Problema detetado", "[RoboExplorador R1 desatualizado no índice bateria]",
                bd.validarConsistencia().toString());
        bd.editarRobo("R1", r -> r.setBateria(2));
        consistente(bd);
    }

    /** Remover um robô limpa tudo, larga a carga e arquiva. */
    static void testeRemoverRobo() {
        titulo("R4: remover robô");
        BaseDados bd = DadosTeste.criar();
        igual("Remover R2", "R2", bd.removerRobo("R2").getId());
        igual("Já não está na tabela", null, bd.getRobos().obter("R2"));
        igual("Já não está na árvore", "[R3, R1, R4]", ids(bd.getRobos().listarPorBateria()).toString());
        igual("O artefacto que levava ficou na sala", "S2",
                bd.getArtefactos().obter("A1").getSalaAtual().getId());
        igual("Registos que restam", "[M3]", ids(bd.getRegistos().listar()).toString());
        try {
            igual("Linhas no ficheiro (robô e 2 registos)", 3,
                    Files.readAllLines(DadosTeste.ARQUIVO, StandardCharsets.UTF_8).size());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        for (String linha : bd.getArquivo().getLinhas()) {
            System.out.println("         " + linha);
        }
        igual("Remover outra vez", null, bd.removerRobo("R2"));
        consistente(bd);
    }

    /** Remover um artefacto tira-o também do robô que o leva. */
    static void testeRemoverArtefacto() {
        titulo("R4: remover artefacto");
        BaseDados bd = DadosTeste.criar();
        bd.removerArtefacto("A1");
        igual("Carga do R2", "[A2]", ids(((RoboTransporte) bd.getRobos().obter("R2")).getCarga()).toString());
        igual("Por ordem de peso", "[A2, A3, A4, A5]", ids(bd.getArtefactos().listarPorPeso()).toString());
        consistente(bd);
    }

    /** Remover uma sala trata das estações, robôs e artefactos que lá estavam. */
    static void testeRemoverSala() {
        titulo("R4: remover sala");
        BaseDados bd = DadosTeste.criar();
        bd.removerSala("S1");
        bd.removerSala("S3");
        igual("Robô sem sala", null, bd.getRobos().obter("R1").getSalaAtual());
        igual("Artefacto sem sala", null, bd.getArtefactos().obter("A3").getSalaAtual());
        igual("Estações que restam", 0, bd.getEstacoes().tamanho());
        igual("Entidades arquivadas (2 salas e 2 estações)", 4, bd.getArquivo().getLinhas().size());
        consistente(bd);
    }

    /** Recolhas inválidas são recusadas sem mudar nada. */
    static void testeRecolha() {
        titulo("R4: recolhas e referências inválidas");
        BaseDados bd = DadosTeste.criar();
        LocalDateTime agora = LocalDateTime.of(2026, 10, 3, 9, 0);
        recusa("Explorador não transporta", () -> bd.registarRecolha("M9", "R1", "A5", agora, 1));
        recusa("Excede a capacidade", () -> bd.registarRecolha("M9", "R2", "A5", agora, 1));
        recusa("Salas diferentes", () -> bd.registarRecolha("M9", "R2", "A3", agora, 1));
        bd.editarArtefacto("A5", a -> a.setPesoKg(10));
        recusa("Bateria insuficiente", () -> bd.registarRecolha("M9", "R2", "A5", agora, 80));
        recusa("ID de registo repetido", () -> bd.registarRecolha("M1", "R2", "A5", agora, 1));
        igual("Bateria do R2 não mudou", 50.0, bd.getRobos().obter("R2").getBateria());
        igual("Número de registos não mudou", 3, bd.getRegistos().tamanho());
        Sala fora = new Sala("S99", "FORA", TipoZona.ARMAZEM, 1, 1, LocalDate.of(2026, 1, 1));
        recusa("Robô numa sala não registada", () -> bd.inserirRobo(new RoboExplorador("R9", "Novo", "EX-1",
                10, LocalDate.of(2026, 1, 1), EstadoRobo.OPERACIONAL, fora, 1)));
        consistente(bd);
    }
}
