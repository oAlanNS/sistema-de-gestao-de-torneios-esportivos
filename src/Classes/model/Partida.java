package Classes.model;

public class Partida {

    private int id;
    private Equipe casa;
    private Equipe visitante;
    private int setsEquipeCasa;
    private int setsEquipeVisitante;
    private String comentario;
    private boolean encerrada;

    public Partida(int id, Equipe casa, Equipe visitante) {
        this.id = id;
        this.casa = casa;
        this.visitante = visitante;
        this.setsEquipeCasa = 0;
        this.setsEquipeVisitante = 0;
        this.comentario = "Sem comentários";
        this.encerrada = false;
    }    
    public void registrarResultado(int setsCasa, int setsVisitante) {
        this.setsEquipeCasa = setsCasa;
        this.setsEquipeVisitante = setsVisitante;
        this.encerrada = true;
    } 
    public void registrarResultado(int setsCasa, int setsVisitante, String comentario) {
        registrarResultado(setsCasa, setsVisitante);
        this.comentario = comentario;
    }
    public String exibirResumo(){
        String status;
        if (encerrada) {
            status = "Set(s) Casa: " + setsEquipeCasa + " | Set(s) Visitante: " + setsEquipeVisitante + " | Comentário: " + comentario;
        } else {
            status = "Agendada";
        }
        return "Partida ID: " + id + " | Equipe Casa: " + casa.getNome() + " | Equipe Visitante: " + visitante.getNome() + " | Status: " + status;

    }
    public int getId() {
        return id;
    }
    public Equipe getCasa() {
        return casa;
    }   
    public Equipe getVisitante() {
        return visitante;
    }
    public int getSetsEquipeCasa() {
        return setsEquipeCasa;
    }
    public int getSetsEquipeVisitante() {
        return setsEquipeVisitante;
    }
    public boolean isEncerrada() {
        return encerrada;
    }


}