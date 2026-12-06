package Classes.service;

import Classes.model.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ServicoCampeonato {
    private static ServicoCampeonato instancia;

    private List<Participante> participantes;
    private List<Equipe> equipes;
    private Campeonato campeonato;

    private ServicoCampeonato() {
        this.participantes = new ArrayList<>();
        this.equipes = new ArrayList<>();
        this.campeonato = new Campeonato("Torneio Universitário");
    }

    public static ServicoCampeonato getInstancia() {
        if (instancia == null) {
            instancia = new ServicoCampeonato();
        }
        return instancia;
    }

    public Atleta criarParticipante(
            String tipo,
            String nome,
            String cpf,
            int camisa,
            String posicao,
            String codigoCapitao) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF inválido.");
        }

        if (buscarParticipantePorCpf(cpf) != null) {
            throw new IllegalArgumentException(
                    "Já existe um participante com esse CPF.");
        }

        Atleta novo;
        if (tipo.equalsIgnoreCase("CAPITAO")) {

            if (codigoCapitao == null || codigoCapitao.isBlank()) {
                throw new IllegalArgumentException(
                        "Código do capitão inválido.");
            }

            novo = new Capitao(
                    nome, cpf, camisa, posicao, codigoCapitao);

        } else if (tipo.equalsIgnoreCase("ATLETA")) {

            if (camisa > 0) {
                novo = new Atleta(nome, cpf, camisa, posicao);
            } else {
                novo = new Atleta(nome, cpf);
            }

        } else {
            throw new IllegalArgumentException(
                    "Tipo de participante inválido.");
        }

        participantes.add(novo);

        return novo;
    }

    public Equipe cadastrarEquipe(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }

        if (buscarEquipePorNome(nome) != null) {
            throw new IllegalArgumentException(
                    "Equipe já cadastrada.");
        }

        Equipe equipe = new Equipe(nome);

        equipes.add(equipe);
        campeonato.adicionarEquipe(equipe);

        return equipe;
    }

    public Equipe buscarEquipePorNome(String nome) {

        if (nome == null) {
            return null;
        }

        for (Equipe e : equipes) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                return e;
            }
        }

        return null;
    }

    public Participante buscarParticipantePorCpf(String cpf) {

        if (cpf == null) {
            return null;
        }

        for (Participante p : participantes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }

        return null;
    }

    public void vincularAtleta(String cpf, String nomeEquipe) {

        Participante participante = buscarParticipantePorCpf(cpf);

        Equipe equipe = buscarEquipePorNome(nomeEquipe);

        if (participante == null) {
            throw new IllegalArgumentException(
                    "Participante não encontrado.");
        }

        if (equipe == null) {
            throw new IllegalArgumentException(
                    "Equipe não encontrada.");
        }

        if (!(participante instanceof Atleta)) {
            throw new IllegalArgumentException(
                    "Participante não é um atleta.");
        }

        Atleta atleta = (Atleta) participante;

        for (Equipe e : equipes) {
            if (e.getElenco().contains(atleta)) {
                throw new IllegalArgumentException(
                        "Atleta já pertence a uma equipe.");
            }
        }

        equipe.adicionaAtleta(atleta);
    }

    public Partida criarPartida(
            int id,
            String nomeCasa,
            String nomeVisitante) {

        Equipe casa = buscarEquipePorNome(nomeCasa);
        Equipe visitante = buscarEquipePorNome(nomeVisitante);

        if (casa == null || visitante == null) {
            throw new IllegalArgumentException(
                    "Uma ou ambas as equipes não foram encontradas.");
        }

        if (casa == visitante) {
            throw new IllegalArgumentException(
                    "Uma equipe não pode jogar contra ela mesma.");
        }

        for (Partida p : campeonato.getPartidas()) {
            if (p.getId() == id) {
                throw new IllegalArgumentException(
                        "Já existe uma partida com esse ID.");
            }
        }

        Partida partida = new Partida(id, casa, visitante);

        campeonato.adicionarPartida(partida);

        return partida;
    }

    public void encerrarPartida(
            int idPartida,
            int setsCasa,
            int setsVisitante,
            String observacao) {

        Partida alvo = null;

        for (Partida p : campeonato.getPartidas()) {
            if (p.getId() == idPartida) {
                alvo = p;
                break;
            }
        }

        if (alvo == null) {
            throw new IllegalArgumentException(
                    "Partida não encontrada.");
        }

        if (alvo.isEncerrada()) {
            throw new IllegalStateException(
                    "Esta partida já foi encerrada.");
        }

        if (setsCasa < 0 || setsVisitante < 0
                || setsCasa > 3 || setsVisitante > 3
                || setsCasa == setsVisitante
                || Math.max(setsCasa, setsVisitante) != 3) {

            throw new IllegalArgumentException(
                    "Resultado inválido. Uma equipe deve vencer por 3 sets.");
        }

        if (observacao == null || observacao.isBlank()) {
            alvo.registrarResultado(setsCasa, setsVisitante);
        } else {
            alvo.registrarResultado(
                    setsCasa, setsVisitante, observacao);
        }

        if (setsCasa > setsVisitante) {

            alvo.getCasa().adicionaPontos(3);
            alvo.getCasa().registroVitoria(true);

        } else {

            alvo.getVisitante().adicionaPontos(3);
            alvo.getVisitante().registroVitoria(true);
        }
    }

    public List<Equipe> getTabelaOrdenada() {

        List<Equipe> tabela = new ArrayList<>(equipes);

        tabela.sort(
                Comparator.comparingInt(Equipe::calcularPontuacao)
                        .reversed()
                        .thenComparing(
                                Comparator.comparingInt(
                                        Equipe::getVitorias).reversed()));

        return tabela;
    }

    public List<Participante> getParticipantes() {
        return participantes;
    }

    public List<Equipe> getEquipes() {
        return equipes;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }
}
