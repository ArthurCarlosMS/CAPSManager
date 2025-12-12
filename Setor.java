import java.util.ArrayList;

/**
 * Representa um Setor genérico do CAPS.
 * RH, Enfermagem e Farmacia podem herdar deste.
 */
public class Setor {

    private String nome;
    private String descricao;
    private Funcionario coordenador;
    private ArrayList<Funcionario> funcionarios;

    public Setor() {
        this.funcionarios = new ArrayList<>();
    }

    public Setor(String nome, String descricao, Funcionario coordenador) {
        this();
        this.nome = nome;
        this.descricao = descricao;
        this.coordenador = coordenador;
        if (coordenador != null) addFuncionario(coordenador);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Funcionario getCoordenador() {
        return coordenador;
    }

    public void setCoordenador(Funcionario coordenador) {
        this.coordenador = coordenador;
        if (coordenador != null && !funcionarios.contains(coordenador)) addFuncionario(coordenador);
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void addFuncionario(Funcionario f) {
        if (f != null && !funcionarios.contains(f)) {
            funcionarios.add(f);
            // tenta associar setor ao funcionário se houver método compatível
            try {
                f.setSetor(this);
            } catch (Exception ignored) {}
        }
    }

    public void removerFuncionario(Funcionario f) {
        if (f != null) funcionarios.remove(f);
    }

    public void listarFuncionarios() {
        System.out.println("Funcionários do setor " + nome + ":");
        for (Funcionario f : funcionarios) {
            System.out.println("- " + f.getNome());
        }
    }
}
