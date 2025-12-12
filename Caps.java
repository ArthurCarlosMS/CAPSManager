import java.util.ArrayList;

public class CAPS {

    private String nome;

    private ArrayList<Funcionario> funcionarios;
    private ArrayList<UsuarioCAPS> usuarios;
    private ArrayList<Prontuario> prontuarios;

    private Setor setor;

    public CAPS(String nome, Setor setor) {
        this.nome = nome;
        this.setor = setor;
        this.funcionarios = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prontuarios = new ArrayList<>();
    }

    // ----------------------------
    // Getters e Setters
    // ----------------------------

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public ArrayList<UsuarioCAPS> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Prontuario> getProntuarios() {
        return prontuarios;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    // ----------------------------
    // Métodos de Gerenciamento
    // ----------------------------

    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public void adicionarUsuario(UsuarioCAPS usuario) {
        usuarios.add(usuario);
    }

    public void adicionarProntuario(Prontuario prontuario) {
        prontuarios.add(prontuario);
    }

    public void exibirFuncionarios() {
        System.out.println("Funcionários do CAPS " + nome + ":");
        for (Funcionario f : funcionarios) {
            System.out.println("- " + f.getNome());
        }
    }

    public void exibirUsuarios() {
        System.out.println("Usuários atendidos pelo CAPS " + nome + ":");
        for (UsuarioCAPS u : usuarios) {
            System.out.println("- " + u.getNome());
        }
    }

    public void exibirProntuarios() {
        System.out.println("Prontuários do CAPS " + nome + ":");
        for (Prontuario p : prontuarios) {
            System.out.println("- Prontuário de " + p.getUsuario().getNome());
        }
    }
}
