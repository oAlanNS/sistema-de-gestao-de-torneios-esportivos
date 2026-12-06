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

    public Atleta criarParticipante(String tipo, String nome, String cpf, int camisa, String posicao,
            String codigoCapitao) {
        Atleta novo;
        if (tipo.equalsIgnoreCase("CAPITAO")) {
            novo = new Capitao(nome, cpf, camisa, posicao, codigoCapitao);
        } else if (camisa > 0) {
            novo = new Atleta(nome, cpf, camisa, posicao);
        } else {
            novo = new Atleta(nome, cpf);
        }
        participantes.add(novo);
        return novo;
    }

    public Equipe cadastrarEquipe(String nome) {
        Equipe equipe = new Equipe(nome);
        equipes.add(equipe);
        return equipe;
    }

    public Equipe buscarEquipePorNome(String nome) {
        for (Equipe e : equipes) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                return e;
            }
        }
        return null;
    }

    public Participante buscarParticipantePorCpf(String cpf) {
        for (Participante p : participantes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public void encerrarPartida(int idPartida, int setsCasa, int setsVisitante, String observacao) {
        Partida alvo = null;
        for (Partida p : campeonato.getPartidas()) {
            if (p.getId() == idPartida) {
                alvo = p;
                break;
            }
        }

        if (alvo == null) {
            throw new IllegalArgumentException("Partida não encontrada.");
        }
        if (alvo.isEncerrada()) {
            throw new IllegalStateException("Esta partida já foi encerrada.");
        }

        if (observacao == null || observacao.isBlank()) {
            alvo.registrarResultado(setsCasa, setsVisitante);
        } else {
            alvo.registrarResultado(setsCasa, setsVisitante, observacao);
        }

        if (setsCasa > setsVisitante) {
            alvo.registrarResultado(setsCasa + 3, setsVisitante + 0);
        } else {
            alvo.registrarResultado(setsCasa + 0, setsVisitante + 3);
        }
    }

    public List<Equipe> getTabelaOrdenada() {
        equipes.sort(Comparator.comparingInt(Equipe::calcularPontuacao).reversed());
        return equipes;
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