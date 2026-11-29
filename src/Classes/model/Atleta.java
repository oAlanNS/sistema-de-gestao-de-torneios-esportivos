package Classes.model;

public class Atleta extends Participante {
    private int numeroCamisa;
    private String posicao;

    public Atleta(String nome,String cpf, int numeroCamisa, String posicao){
        super(nome,cpf);
        this.numeroCamisa = numeroCamisa;
        this.posicao = posicao;
    }
    public Atleta(String nome, String cpf) {
        super(nome, cpf);
        this.numeroCamisa = 0;
        this.posicao = "Geral";
    }
    @Override
    public String getFuncao() {
        return "Atleta";
    }
    @Override
    public String exibirDados() {
        return super.exibirDados() + " | Camisa: #" + numeroCamisa + " (" + posicao + ")";
    }

    public int getNumeroCamisa(){
        return numeroCamisa;
    }
    public void setNumeroCamisa(int numeroCamisa){
        this.numeroCamisa = numeroCamisa;
    }
    public String getPosicao() { 
        return posicao; 
    }
    public void setPosicao(String posicao) { 
        this.posicao = posicao; 
    }
}
