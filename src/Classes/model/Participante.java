package Classes.model;
public abstract class Participante {
    private String nome;
    private String cpf;

    public Participante(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
    }

    public abstract String getFuncao();

    public String exibirDados() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Função: " + getFuncao();
    }

    public String getNome() {
         return nome; 
    }
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    public String getCpf() {
        return cpf; 
    }
    public void setCpf(String cpf) {
        this.cpf = cpf; 
    }
}
