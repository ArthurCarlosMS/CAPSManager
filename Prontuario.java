import java.util.ArrayList;

public class Prontuario {

    private UsuarioCAPS usuario;
    private ArrayList<Atendimento> atendimentos;

    public Prontuario(UsuarioCAPS usuario) {
        this.usuario = usuario;
        this.atendimentos = new ArrayList<>();
    }

    // ----------------------------
    // Getters e Setters
    // ----------------------------

    public UsuarioCAPS getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioCAPS usuario) {
        this.usuario = usuario;
    }

    public ArrayList<Atendimento> getAtendimentos() {
        return atendimentos;
    }

    // ----------------------------
    // Métodos de Gerenciamento
    // ----------------------------

    public void adicionarAtendimento(Atendimento atendimento) {
        atendimentos.add(atendimento);
    }

    public void exibirAtendimentos() {
        System.out.println("Atendimentos do usuário: " + usuario.getNome());
        for (Atendimento a : atendimentos) {
            System.out.println("- " + a.getDescricao());
        }
    }
}
