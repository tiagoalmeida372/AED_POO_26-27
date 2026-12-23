package pt.ufp.robolabyrinth.testes;

import pt.ufp.robolabyrinth.gestao.BaseDados;
import pt.ufp.robolabyrinth.modelo.CristalEnergetico;
import pt.ufp.robolabyrinth.modelo.EstacaoManutencao;
import pt.ufp.robolabyrinth.modelo.EstadoRobo;
import pt.ufp.robolabyrinth.modelo.MaterialRadioativo;
import pt.ufp.robolabyrinth.modelo.ReliquiaTecnologica;
import pt.ufp.robolabyrinth.modelo.RoboExplorador;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;
import pt.ufp.robolabyrinth.modelo.Sala;
import pt.ufp.robolabyrinth.modelo.TipoZona;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Dados de entrada dos testes. Cada teste começa com uma base de dados nova, igual para todos. */
final class DadosTeste {

    /** Ficheiro de arquivo usado nos testes. */
    static final Path ARQUIVO = Paths.get("dados", "arquivo_testes.txt");

    /** Classe utilitária: não se criam objetos. */
    private DadosTeste() { }

    /**
     * Cria uma base de dados vazia, com o ficheiro de arquivo limpo.
     *
     * @return base de dados vazia
     */
    static BaseDados vazia() {
        try {
            Files.deleteIfExists(ARQUIVO);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return new BaseDados(ARQUIVO);
    }

    /**
     * Cria uma base de dados com 4 salas, 4 robôs, 5 artefactos, 2 estações e 3 registos de missão.
     * R1 e R2 têm a mesma bateria de propósito, para testar valores repetidos na árvore.
     *
     * @return base de dados preenchida
     */
    static BaseDados criar() {
        BaseDados bd = vazia();
        Sala s1 = new Sala("S1", "ENT-01", TipoZona.ENTRADA, 1, 0.5, LocalDate.of(2026, 1, 10));
        Sala s2 = new Sala("S2", "LAB-01", TipoZona.LABORATORIO, 3, 4, LocalDate.of(2026, 3, 5));
        Sala s3 = new Sala("S3", "LAB-02", TipoZona.LABORATORIO, 5, 6.5, LocalDate.of(2026, 5, 20));
        Sala s4 = new Sala("S4", "CON-01", TipoZona.CONTAMINADA, 5, 9.5, LocalDate.of(2026, 8, 1));
        bd.inserirSala(s1);
        bd.inserirSala(s2);
        bd.inserirSala(s3);
        bd.inserirSala(s4);

        bd.inserirRobo(new RoboExplorador("R1", "Batedor", "EX-100", 50, LocalDate.of(2026, 2, 1),
                EstadoRobo.OPERACIONAL, s1, 30));
        bd.inserirRobo(new RoboTransporte("R2", "Mula", "TR-500", 50, LocalDate.of(2026, 6, 15),
                EstadoRobo.OPERACIONAL, s2, 100));
        bd.inserirRobo(new RoboExplorador("R3", "Lince", "EX-200", 15, LocalDate.of(2025, 11, 30),
                EstadoRobo.A_CARREGAR, s1, 45));
        bd.inserirRobo(new RoboTransporte("R4", "Mulato", "TR-900", 95, LocalDate.of(2026, 9, 1),
                EstadoRobo.OPERACIONAL, s4, 300));

        bd.inserirArtefacto(new ReliquiaTecnologica("A1", "Rádio antigo", 12, 60, 0, s2, 1938));
        bd.inserirArtefacto(new CristalEnergetico("A2", "Cristal azul", 5, 85, 3, s2, 40));
        bd.inserirArtefacto(new CristalEnergetico("A3", "Cristal vermelho", 8, 70, 5, s3, 90));
        bd.inserirArtefacto(new MaterialRadioativo("A4", "Barra de urânio", 40, 95, 9, s4, 12.5));
        bd.inserirArtefacto(new ReliquiaTecnologica("A5", "Computador antigo", 90, 85, 1, s2, 1975));

        bd.inserirEstacao(new EstacaoManutencao("E1", "Oficina Norte", s1, 2, LocalDate.of(2026, 4, 1)));
        bd.inserirEstacao(new EstacaoManutencao("E2", "Oficina Sul", s3, 5, LocalDate.of(2026, 7, 1)));

        bd.registarRecolha("M1", "R2", "A1", LocalDateTime.of(2026, 10, 1, 9, 0), 5);
        bd.registarRecolha("M2", "R2", "A2", LocalDateTime.of(2026, 10, 1, 10, 30), 3);
        bd.registarRecolha("M3", "R4", "A4", LocalDateTime.of(2026, 10, 2, 15, 0), 20);
        // Repõe a bateria do R2 para ficar igual à do R1.
        bd.editarRobo("R2", r -> r.setBateria(50));
        return bd;
    }
}
