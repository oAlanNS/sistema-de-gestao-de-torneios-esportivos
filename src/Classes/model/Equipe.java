package Classes.model;

import java.util.ArrayList;
import java.util.List;

public class Equipe implements Classificacao {

    private String nome;
    private int pontos;
    private int vitorias;
    private List<Atleta> elenco;

    public Equipe(String nome) {
        this.nome = nome;
        this.pontos = 0;
        this.vitorias = 0;
        this.elenco = new ArrayList<>();
    }

    public void adicionaAtleta(Atleta atleta){
        this.elenco.add(atleta);
    }
    public void removerAtleta(Atleta atleta){
        this.elenco.remove(atleta);
    }
    public void registroVitoria(boolean venceu){
        if (venceu){
            this.vitorias++;
        }
    
    }
    public void adicionaPontos(int pts){
        this.pontos += pts;
    }

    @Override
    public int calcularPontuacao() {
        return this.pontos;
    }

    @Override
    public String obterResumoClassificacao() {
        return String.format("%-20s | Pts: %2d | Vitórias: %2d | Atletas: %d",
            nome, pontos, vitorias, elenco.size());
    }

    public String getNome (){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public int getVitorias() {
        return vitorias;
    }
    public List<Atleta> getElenco() {
        return elenco;
    }
  
}
