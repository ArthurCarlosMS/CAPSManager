import java.util.ArrayList;

public class Funcionario {

    private String nome;
    private String cargo;
    private String setor;
    private double salario;
    private String cpf;

    private ArrayList<UsuarioCAPS> usuarios;
    private ArrayList<Atendimento> atendimentos;

    public Funcionario(String nome, String cargo, String setor, double salario, String cpf) {
        this.nome = nome;
        this.cargo = cargo;
        this.setor = setor;
        this.salario = salario;
        this.cpf = cpf;

        this.usuarios = new ArrayList<>();
        this.atendimentos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ArrayList<UsuarioCAPS> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<UsuarioCAPS> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<Atendimento> getAtendimentos() {
        return atendimentos;
    }

    public void setAtendimentos(ArrayList<Atendimento> atendimentos) {
        this.atendimentos = atendimentos;
    }

    public boolean validarCPF() {
        return cpf != null && cpf.length() == 11;
    }
}
