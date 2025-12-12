public class AssistenteSocial extends Funcionario {
    private String registro; // ex: conselho/região
    private String areaAtuacao; // opcional

    public AssistenteSocial() { super(); }

    public AssistenteSocial(String nome, String cpf, double salario, String registro, String areaAtuacao) {
        super(nome, cpf, "Assistente Social", salario);
        this.registro = registro;
        this.areaAtuacao = areaAtuacao;
    }

    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public String getAreaAtuacao() { return areaAtuacao; }
    public void setAreaAtuacao(String areaAtuacao) { this.areaAtuacao = areaAtuacao; }

    @Override
    public String toString() {
        return "AssistenteSocial{" + super.toString() +
                ", registro='" + registro + '\'' +
                ", areaAtuacao='" + areaAtuacao + '\'' +
                '}';
    }
}