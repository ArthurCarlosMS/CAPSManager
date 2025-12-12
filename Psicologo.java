public class Psicologo extends Funcionario {
    private String crp; // registro profissional
    private String abordagensTerapeuticas; // exemplo: "TCC, Psicanálise"

    public Psicologo() { super(); }

    public Psicologo(String nome, String cpf, double salario, String crp, String abordagensTerapeuticas) {
        super(nome, cpf, "Psicólogo", salario);
        this.crp = crp;
        this.abordagensTerapeuticas = abordagensTerapeuticas;
    }

    public String getCrp() { return crp; }
    public void setCrp(String crp) { this.crp = crp; }

    public String getAbordagensTerapeuticas() { return abordagensTerapeuticas; }
    public void setAbordagensTerapeuticas(String abordagensTerapeuticas) {
        this.abordagensTerapeuticas = abordagensTerapeuticas;
    }

    @Override
    public String toString() {
        return "Psicologo{" + super.toString() +
                ", crp='" + crp + '\'' +
                ", abordagensTerapeuticas='" + abordagensTerapeuticas + '\'' +
                '}';
    }
}