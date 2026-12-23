package pt.ufp.robolabyrinth.testes;

import pt.ufp.robolabyrinth.estruturas.TabelaHash;
import pt.ufp.robolabyrinth.gestao.BaseDados;
import pt.ufp.robolabyrinth.modelo.Sala;
import pt.ufp.robolabyrinth.modelo.TipoZona;

import java.time.LocalDate;
import java.util.TreeSet;

import static pt.ufp.robolabyrinth.testes.Verificador.ids;
import static pt.ufp.robolabyrinth.testes.Verificador.igual;
import static pt.ufp.robolabyrinth.testes.Verificador.mostrar;
import static pt.ufp.robolabyrinth.testes.Verificador.titulo;

/** Testes do R2: tabela de símbolos sem ordem (hash). */
final class TestesR2 {

    /** Classe de testes: não se criam objetos. */
    private TestesR2() { }

    /** Corre todos os testes do R2. */
    static void executar() {
        testeTabela();
        testeTodasAsEntidades();
    }

    /** Inserir, obter, editar, listar e remover diretamente na tabela. */
    static void testeTabela() {
        titulo("R2: operações da tabela de hash");
        TabelaHash<Sala> st = new TabelaHash<>();
        Sala s = new Sala("S9", "TST-01", TipoZona.ARMAZEM, 2, 1, LocalDate.of(2026, 1, 1));
        igual("Inserir", true, st.inserir(s));
        igual("Inserir ID repetido é recusado", false, st.inserir(s));
        igual("Obter devolve o mesmo objeto", true, st.obter("S9") == s);
        igual("Editar", true, st.editar("S9", x -> x.setCodigo("TST-99")));
        igual("Código depois de editar", "TST-99", st.obter("S9").getCodigo());
        igual("Editar ID inexistente", false, st.editar("X", x -> x.setCodigo("?")));
        igual("Listar", "[S9]", ids(st.listar()).toString());
        igual("Remover", true, st.remover("S9") == s);
        igual("Remover outra vez", null, st.remover("S9"));
        igual("Tamanho final", 0, st.tamanho());
    }

    /** Há uma tabela por entidade. */
    static void testeTodasAsEntidades() {
        titulo("R2: listagem de todas as tabelas");
        BaseDados bd = DadosTeste.criar();
        igual("Salas", "[S1, S2, S3, S4]", new TreeSet<>(ids(bd.getSalas().listar())).toString());
        mostrar(bd.getSalas().listar());
        igual("Robôs", "[R1, R2, R3, R4]", new TreeSet<>(ids(bd.getRobos().listar())).toString());
        mostrar(bd.getRobos().listar());
        igual("Artefactos", "[A1, A2, A3, A4, A5]",
                new TreeSet<>(ids(bd.getArtefactos().listar())).toString());
        mostrar(bd.getArtefactos().listar());
        igual("Estações", "[E1, E2]", new TreeSet<>(ids(bd.getEstacoes().listar())).toString());
        mostrar(bd.getEstacoes().listar());
        igual("Registos", "[M1, M2, M3]", new TreeSet<>(ids(bd.getRegistos().listar())).toString());
        mostrar(bd.getRegistos().listar());
    }
}
