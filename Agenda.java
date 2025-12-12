import java.util.Date;

public class Agenda {

    private Date data;
    private String horario;

    private Funcionario funcionario;

    public Agenda(Date data, String horario, Funcionario funcionario) {
        this.data = data;
        this.horario = horario;
        this.funcionario = funcionario;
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

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    // ----------------------------
    // Método auxiliar
    // ----------------------------

    public void exibirAgenda() {
        System.out.println("Agenda:");
        System.out.println("Data: " + data);
        System.out.println("Horário: " + horario);
        System.out.println("Funcionário: " + funcionario.getNome());
    }
}
