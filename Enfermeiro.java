public class Enfermeiro extends Funcionario {
    private String coren; // registro profissional
    private String nivel; // ex: "Enfermeiro Chefe", "Técnico" (se necessário)

    public Enfermeiro() { super(); }

    public Enfermeiro(String nome, String cpf, double salario, String coren, String nivel) {
        super(nome, cpf, "Enfermeiro", salario);
        this.coren = coren;
        this.nivel = nivel;
    }

    public String getCoren() { return coren; }
    public void setCoren(String coren) { this.coren = coren; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    @Override
    public String toString() {
        return "Enfermeiro{" + super.toString() +
                ", coren='" + coren + '\'' +
                ", nivel='" + nivel + '\'' +
                '}';
    }
}