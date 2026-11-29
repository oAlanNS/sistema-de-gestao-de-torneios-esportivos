package Classes.model;

public class Capitao extends Atleta {
    private String codigoAutorizacao;

    public Capitao(String nome, String cpf, int numeroCamisa, String posicao, String codigoAutorizacao) {
        super(nome, cpf, numeroCamisa, posicao);
        this.codigoAutorizacao = codigoAutorizacao;
    }

    @Override
    public String getFuncao() {
        return "Capitão da Equipe";
    }

    @Override
    public String exibirDados() {
        return super.exibirDados() + " | Cód. Capitão: " + codigoAutorizacao;
    }

    public String getCodigoAutorizacao() {
         return codigoAutorizacao; 
        }
    public void setCodigoAutorizacao(String codigoAutorizacao) {
         this.codigoAutorizacao = codigoAutorizacao; 
        }
}
