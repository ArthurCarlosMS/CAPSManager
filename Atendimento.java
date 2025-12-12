import java.util.Date;

public class Atendimento {

    private Date data;
    private String descricao;

    private Funcionario funcionario;
    private UsuarioCAPS usuario;

    public Atendimento(Date data, String descricao, Funcionario funcionario, UsuarioCAPS usuario) {
        this.data = data;
        this.descricao = descricao;
        this.funcionario = funcionario;
        this.usuario = usuario;
    }

    // ----------------------------
    // Getters e Setters
    // ----------------------------

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public UsuarioCAPS getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioCAPS usuario) {
        this.usuario = usuario;
    }

    // ----------------------------
    // Métodos Auxiliares
    // ----------------------------

    public void exibirAtendimento() {
        System.out.println("Atendimento em: " + data);
        System.out.println("Descrição: " + descricao);
        System.out.println("Profissional: " + funcionario.getNome());
        System.out.println("Usuário: " + usuario.getNome());
    }
}
