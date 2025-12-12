public class Farmaceutico extends Funcionario {
    private String crf; // registro profissional
    private String areaAtuacao;

    public Farmaceutico() { super(); }

    public Farmaceutico(String nome, String cpf, double salario, String crf, String areaAtuacao) {
        super(nome, cpf, "Farmacêutico", salario);
        this.crf = crf;
        this.areaAtuacao = areaAtuacao;
    }

    public String getCrf() { return crf; }
    public void setCrf(String crf) { this.crf = crf; }

    public String getAreaAtuacao() { return areaAtuacao; }
    public void setAreaAtuacao(String areaAtuacao) { this.areaAtuacao = areaAtuacao; }

    @Override
    public String toString() {
        return "Farmaceutico{" + super.toString() +
                ", crf='" + crf + '\'' +
                ", areaAtuacao='" + areaAtuacao + '\'' +
                '}';
    }
}