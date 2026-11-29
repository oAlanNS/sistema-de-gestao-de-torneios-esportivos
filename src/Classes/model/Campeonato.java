package Classes.model;
import java.util.ArrayList;
import java.util.List;

public class Campeonato {
    private String nome;
    private List<Partida> partidas;

    public Campeonato(String nome) {
        this.nome = nome;
        this.partidas = new ArrayList<>();
    }

    public Partida criarPartida(Equipe casa, Equipe visitante) {
        Partida nova = new Partida(partidas.size() + 1, casa, visitante);
        this.partidas.add(nova);
        return nova;
    }

    public String getNome() { 
        return nome; 
    }
    public List<Partida> getPartidas() { 
        return partidas; 
    }
}
