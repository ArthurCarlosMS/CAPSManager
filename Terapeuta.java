public class Terapeuta extends Funcionario {
    private String especialidade; // ex: "Terapia Ocupacional"
    private int cargaHorariaSemanal;

    public Terapeuta() { super(); }

    public Terapeuta(String nome, String cpf, double salario, String especialidade, int cargaHorariaSemanal) {
        super(nome, cpf, "Terapeuta", salario);
        this.especialidade = especialidade;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public int getCargaHorariaSemanal() { return cargaHorariaSemanal; }
    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    @Override
    public String toString() {
        return "Terapeuta{" + super.toString() +
                ", especialidade='" + especialidade + '\'' +
                ", cargaHorariaSemanal=" + cargaHorariaSemanal +
                '}';
    }
}