public class Psiquiatra extends Funcionario {
    private String crm; // registro médico
    private String especialidadeMedica; // se aplicável

    public Psiquiatra() { super(); }

    public Psiquiatra(String nome, String cpf, double salario, String crm, String especialidadeMedica) {
        super(nome, cpf, "Psiquiatra", salario);
        this.crm = crm;
        this.especialidadeMedica = especialidadeMedica;
    }

    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }

    public String getEspecialidadeMedica() { return especialidadeMedica; }
    public void setEspecialidadeMedica(String especialidadeMedica) { this.especialidadeMedica = especialidadeMedica; }

    @Override
    public String toString() {
        return "Psiquiatra{" + super.toString() +
                ", crm='" + crm + '\'' +
                ", especialidadeMedica='" + especialidadeMedica + '\'' +
                '}';
    }
}