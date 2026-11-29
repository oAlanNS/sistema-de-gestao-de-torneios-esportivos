package Classes.model;

import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class Campeonato {

    private String nome;
    private List<Equipe> equipes;
    private List<Partida> partidas;

    public Campeonato(String nome) {
        this.nome = nome;
        this.equipes = new ArrayList<>();
        this.partidas = new ArrayList<>();
    }

    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    public void removerEquipe(Equipe equipe) {
        equipes.remove(equipe);
    }

    public void adicionarPartida(Partida partida) {
        partidas.add(partida);
    }

    public void removerPartida(Partida partida) {
        partidas.remove(partida);
    }

    public String exibirResumo() {
        return "Campeonato: " + nome + " | As Equipes: " + equipes.size() + " | Partidas: " + partidas.size();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Equipe> getEquipes() {
        return equipes;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }
}
