import java.util.ArrayList;

/**
 * Classe base para usuários atendidos no CAPS.
 */
public class UsuarioCAPS {

    private String nome;
    private String cpf;
    private int idade;
    private String endereco;
    private String telefone;
    private String tipoTerapia;      // tipo de terapia aplicada
    private String servicoAtendido;  // ex: Enfermagem, Terapia, Psicologia

    // Relação 1..N com Atendimento (implementado depois)
    private ArrayList<Atendimento> atendimentos = new ArrayList<>();

    // Relação 1..1 com Prontuario
    private Prontuario prontuario;

    public UsuarioCAPS() {}

    public UsuarioCAPS(String nome, String cpf, int idade, String endereco, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getTipoTerapia() { return tipoTerapia; }
    public void setTipoTerapia(String tipoTerapia) { this.tipoTerapia = tipoTerapia; }

    public String getServicoAtendido() { return servicoAtendido; }
    public void setServicoAtendido(String servicoAtendido) { this.servicoAtendido = servicoAtendido; }

    public ArrayList<Atendimento> getAtendimentos() { return atendimentos; }
    public void setAtendimentos(ArrayList<Atendimento> atendimentos) { this.atendimentos = atendimentos; }

    public void registrarAtendimento(Atendimento atendimento) {
        this.atendimentos.add(atendimento);
    }

    public Prontuario getProntuario() { return prontuario; }
    public void setProntuario(Prontuario prontuario) { this.prontuario = prontuario; }

    @Override
    public String toString() {
        return "UsuarioCAPS{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", idade=" + idade +
                ", endereco='" + endereco + '\'' +
                ", telefone='" + telefone + '\'' +
                ", tipoTerapia='" + tipoTerapia + '\'' +
                ", servicoAtendido='" + servicoAtendido + '\'' +
                '}';
    }
}
