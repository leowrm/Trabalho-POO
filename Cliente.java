import java.util.ArrayList;

public class Cliente extends Pessoa{
    private String telefone;
    private String cep;
    private String endereco;
    private String cidade;
    private String estado;
    private ArrayList<PacoteViagem> pacotes;

    public Cliente(String nome, String cpf, int idade, String telefone) {
        super(nome, cpf, idade);
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<PacoteViagem> getPacotes() {
        return pacotes;
    }

    public void setPacotes(ArrayList<PacoteViagem> pacotes) {
        this.pacotes = pacotes;
    }

    public void adicionarPacote(PacoteViagem pacote){
        pacotes.add(pacote);
    }

    public void listarPacote(){

    }

    @Override
    public void apresentar() {
        super.apresentar();

    }
}
