package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.modelo.Artefacto;
import pt.ufp.robolabyrinth.modelo.EstacaoManutencao;
import pt.ufp.robolabyrinth.modelo.EstadoRobo;
import pt.ufp.robolabyrinth.modelo.RegistoMissao;
import pt.ufp.robolabyrinth.modelo.Robo;
import pt.ufp.robolabyrinth.modelo.RoboTransporte;
import pt.ufp.robolabyrinth.modelo.Sala;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Ponto de entrada da aplicação: junta todos os gestores e trata das regras entre entidades diferentes (R4).
 * Por exemplo, ao remover uma sala é preciso tratar dos robôs que lá estão.
 */
public class BaseDados {

    /** Salas. */
    private final GestorSalas salas = new GestorSalas();

    /** Robôs. */
    private final GestorRobos robos = new GestorRobos();

    /** Artefactos. */
    private final GestorArtefactos artefactos = new GestorArtefactos();

    /** Estações de manutenção. */
    private final GestorEstacoes estacoes = new GestorEstacoes();

    /** Registos de missão. */
    private final GestorRegistos registos = new GestorRegistos();

    /** Arquivo das entidades removidas. */
    private final Arquivo arquivo;

    /**
     * Cria uma base de dados vazia.
     *
     * @param ficheiroArquivo ficheiro onde se arquivam as entidades removidas
     */
    public BaseDados(Path ficheiroArquivo) {
        this.arquivo = new Arquivo(ficheiroArquivo);
    }

    /**
     * Salas.
     *
     * @return gestor, para consultar e pesquisar
     */
    public GestorSalas getSalas() {
        return salas;
    }

    /**
     * Robôs.
     *
     * @return gestor, para consultar e pesquisar
     */
    public GestorRobos getRobos() {
        return robos;
    }

    /**
     * Artefactos.
     *
     * @return gestor, para consultar e pesquisar
     */
    public GestorArtefactos getArtefactos() {
        return artefactos;
    }

    /**
     * Estações de manutenção.
     *
     * @return gestor, para consultar e pesquisar
     */
    public GestorEstacoes getEstacoes() {
        return estacoes;
    }

    /**
     * Registos de missão.
     *
     * @return gestor, para consultar e pesquisar
     */
    public GestorRegistos getRegistos() {
        return registos;
    }

    /**
     * Arquivo das entidades removidas.
     *
     * @return arquivo
     */
    public Arquivo getArquivo() {
        return arquivo;
    }

    /**
     * Insere uma sala.
     *
     * @param sala entidade a inserir
     * @return false se o ID já existir
     */
    public boolean inserirSala(Sala sala) {
        return salas.inserir(sala);
    }

    /**
     * Insere um robô. As entidades a que se refere têm de estar registadas.
     *
     * @param robo entidade a inserir
     * @return false se o ID já existir
     */
    public boolean inserirRobo(Robo robo) {
        exigirSala(robo.getSalaAtual());
        if (robo instanceof RoboTransporte) {
            for (Artefacto a : ((RoboTransporte) robo).getCarga()) {
                exigir(artefactos.contem(a), "Artefacto não registado: " + a.getId());
            }
        }
        return robos.inserir(robo);
    }

    /**
     * Insere um artefacto. As entidades a que se refere têm de estar registadas.
     *
     * @param artefacto entidade a inserir
     * @return false se o ID já existir
     */
    public boolean inserirArtefacto(Artefacto artefacto) {
        exigirSala(artefacto.getSalaAtual());
        return artefactos.inserir(artefacto);
    }

    /**
     * Insere uma estação. As entidades a que se refere têm de estar registadas.
     *
     * @param estacao entidade a inserir
     * @return false se o ID já existir
     */
    public boolean inserirEstacao(EstacaoManutencao estacao) {
        exigirSala(estacao.getSala());
        return estacoes.inserir(estacao);
    }

    /**
     * Edita uma sala e atualiza todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code x -> x.set...(valor)}
     * @return false se o ID não existir
     */
    public boolean editarSala(String id, Consumer<? super Sala> alteracao) {
        return salas.editar(id, alteracao);
    }

    /**
     * Edita um robô e atualiza todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code x -> x.set...(valor)}
     * @return false se o ID não existir
     */
    public boolean editarRobo(String id, Consumer<? super Robo> alteracao) {
        return robos.editar(id, alteracao);
    }

    /**
     * Edita um artefacto e atualiza todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code x -> x.set...(valor)}
     * @return false se o ID não existir
     */
    public boolean editarArtefacto(String id, Consumer<? super Artefacto> alteracao) {
        return artefactos.editar(id, alteracao);
    }

    /**
     * Edita uma estação e atualiza todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code x -> x.set...(valor)}
     * @return false se o ID não existir
     */
    public boolean editarEstacao(String id, Consumer<? super EstacaoManutencao> alteracao) {
        return estacoes.editar(id, alteracao);
    }

    /**
     * Edita um registo de missão e atualiza todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code x -> x.set...(valor)}
     * @return false se o ID não existir
     */
    public boolean editarRegisto(String id, Consumer<? super RegistoMissao> alteracao) {
        return registos.editar(id, alteracao);
    }

    /**
     * Regista a recolha de um artefacto: o artefacto sai da sala e entra no robô, a bateria desce e fica
     * um registo de missão. Primeiro verifica tudo e só depois altera, para nunca ficar a meio.
     *
     * @param idRegisto    ID do novo registo
     * @param idRobo       ID de um robô de transporte operacional
     * @param idArtefacto  ID de um artefacto na mesma sala do robô
     * @param timestamp    data e hora da recolha
     * @param energiaGasta percentagem de bateria gasta
     * @return registo criado
     * @throws IllegalArgumentException se alguma regra não for cumprida
     */
    public RegistoMissao registarRecolha(String idRegisto, String idRobo, String idArtefacto,
            LocalDateTime timestamp, double energiaGasta) {
        Robo robo = robos.obter(idRobo);
        Artefacto artefacto = artefactos.obter(idArtefacto);
        exigir(robo instanceof RoboTransporte, "Não é um robô de transporte registado: " + idRobo);
        exigir(artefacto != null, "Artefacto não registado: " + idArtefacto);
        exigir(robo.getEstado() == EstadoRobo.OPERACIONAL, "O robô não está operacional: " + idRobo);
        Sala sala = artefacto.getSalaAtual();
        exigir(sala != null && robo.getSalaAtual() == sala, "O robô e o artefacto não estão na mesma sala");
        exigir(((RoboTransporte) robo).podeCarregar(artefacto), "Capacidade de carga excedida: " + idRobo);
        RegistoMissao registo = new RegistoMissao(idRegisto, robo, artefacto, sala, timestamp,
                artefacto.getPesoKg(), energiaGasta);
        exigir(robo.getBateria() >= energiaGasta, "Bateria insuficiente: " + idRobo);
        exigir(registos.inserir(registo), "Já existe o registo " + idRegisto);

        artefactos.editar(idArtefacto, a -> a.setSalaAtual(null));
        robos.editar(idRobo, r -> {
            ((RoboTransporte) r).carregar(artefacto);
            r.setBateria(r.getBateria() - energiaGasta);
        });
        return registo;
    }

    /**
     * Remove e arquiva um robô. Os artefactos que levava ficam na sala onde ele está, e os seus registos
     * de missão também são arquivados.
     *
     * @param id ID a remover
     * @return robô removido, ou null se não existir
     */
    public Robo removerRobo(String id) {
        Robo robo = robos.obter(id);
        if (robo == null) {
            return null;
        }
        arquivo.arquivar(robo);
        removerRegistosDe(robo);
        if (robo instanceof RoboTransporte) {
            RoboTransporte transporte = (RoboTransporte) robo;
            for (Artefacto a : new ArrayList<>(transporte.getCarga())) {
                transporte.descarregar(a);
                artefactos.editar(a.getId(), x -> x.setSalaAtual(robo.getSalaAtual()));
            }
        }
        return robos.remover(id);
    }

    /**
     * Remove e arquiva um artefacto. Sai também da carga do robô que o levava, e os seus registos de
     * missão são arquivados.
     *
     * @param id ID a remover
     * @return artefacto removido, ou null se não existir
     */
    public Artefacto removerArtefacto(String id) {
        Artefacto artefacto = artefactos.obter(id);
        if (artefacto == null) {
            return null;
        }
        arquivo.arquivar(artefacto);
        removerRegistosDe(artefacto);
        for (Robo r : robos.listar()) {
            if (r instanceof RoboTransporte) {
                ((RoboTransporte) r).descarregar(artefacto);
            }
        }
        return artefactos.remover(id);
    }

    /**
     * Remove e arquiva uma sala. As estações instaladas nela e os registos de missão dela também são
     * arquivados; os robôs e artefactos que lá estavam ficam sem sala.
     *
     * @param id ID a remover
     * @return sala removida, ou null se não existir
     */
    public Sala removerSala(String id) {
        Sala sala = salas.obter(id);
        if (sala == null) {
            return null;
        }
        arquivo.arquivar(sala);
        removerRegistosDe(sala);
        for (EstacaoManutencao e : estacoes.pesquisar(null, null, sala)) {
            removerEstacao(e.getId());
        }
        for (Robo r : robos.listar()) {
            if (r.getSalaAtual() == sala) {
                robos.editar(r.getId(), x -> x.setSalaAtual(null));
            }
        }
        for (Artefacto a : artefactos.listar()) {
            if (a.getSalaAtual() == sala) {
                artefactos.editar(a.getId(), x -> x.setSalaAtual(null));
            }
        }
        return salas.remover(id);
    }

    /**
     * Remove e arquiva uma estação.
     *
     * @param id ID a remover
     * @return estação removida, ou null se não existir
     */
    public EstacaoManutencao removerEstacao(String id) {
        EstacaoManutencao estacao = estacoes.obter(id);
        if (estacao == null) {
            return null;
        }
        arquivo.arquivar(estacao);
        return estacoes.remover(id);
    }

    /**
     * Remove e arquiva um registo de missão. Não desfaz a recolha.
     *
     * @param id ID a remover
     * @return registo removido, ou null se não existir
     */
    public RegistoMissao removerRegisto(String id) {
        RegistoMissao registo = registos.obter(id);
        if (registo == null) {
            return null;
        }
        arquivo.arquivar(registo);
        return registos.remover(id);
    }

    /**
     * R4: verifica a consistência de toda a base de dados: dentro de cada gestor (tabela e índices) e
     * entre entidades (ninguém aponta para algo que já não existe).
     *
     * @return lista de problemas; vazia se estiver tudo consistente
     */
    public List<String> validarConsistencia() {
        List<String> erros = new ArrayList<>();
        erros.addAll(salas.validarConsistencia());
        erros.addAll(robos.validarConsistencia());
        erros.addAll(artefactos.validarConsistencia());
        erros.addAll(estacoes.validarConsistencia());
        erros.addAll(registos.validarConsistencia());

        List<Artefacto> transportados = new ArrayList<>();
        for (Robo r : robos.listar()) {
            verificar(r.getSalaAtual() == null || salas.contem(r.getSalaAtual()),
                    r.getId() + " está numa sala não registada", erros);
            if (r instanceof RoboTransporte) {
                RoboTransporte t = (RoboTransporte) r;
                verificar(t.getPesoCarga() <= t.getCapacidadeKg(), r.getId() + " excede a capacidade", erros);
                for (Artefacto a : t.getCarga()) {
                    verificar(artefactos.contem(a), r.getId() + " leva um artefacto não registado", erros);
                    verificar(a.getSalaAtual() == null, a.getId() + " está numa sala e num robô", erros);
                    verificar(!transportados.contains(a), a.getId() + " está em dois robôs", erros);
                    transportados.add(a);
                }
            }
        }
        for (Artefacto a : artefactos.listar()) {
            verificar(a.getSalaAtual() == null || salas.contem(a.getSalaAtual()),
                    a.getId() + " está numa sala não registada", erros);
        }
        for (EstacaoManutencao e : estacoes.listar()) {
            verificar(salas.contem(e.getSala()), e.getId() + " está numa sala não registada", erros);
        }
        for (RegistoMissao m : registos.listar()) {
            verificar(robos.contem(m.getRobo()) && artefactos.contem(m.getArtefacto())
                    && salas.contem(m.getSala()), m.getId() + " refere uma entidade não registada", erros);
        }
        return erros;
    }

    /**
     * Remove e arquiva os registos de missão que referem uma entidade.
     *
     * @param entidade robô, artefacto ou sala
     */
    private void removerRegistosDe(Object entidade) {
        for (RegistoMissao m : registos.listar()) {
            if (m.getRobo() == entidade || m.getArtefacto() == entidade || m.getSala() == entidade) {
                removerRegisto(m.getId());
            }
        }
    }

    /**
     * Exige que uma sala, se indicada, esteja registada.
     *
     * @param sala sala a verificar, ou null
     */
    private void exigirSala(Sala sala) {
        exigir(sala == null || salas.contem(sala), "Sala não registada");
    }

    /**
     * Lança uma exceção se a condição falhar.
     *
     * @param condicao condição a cumprir
     * @param mensagem mensagem de erro
     */
    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    /**
     * Acrescenta um erro à lista se a condição falhar.
     *
     * @param condicao condição a cumprir
     * @param mensagem mensagem de erro
     * @param erros    lista onde acrescentar
     */
    private static void verificar(boolean condicao, String mensagem, List<String> erros) {
        if (!condicao) {
            erros.add(mensagem);
        }
    }
}
