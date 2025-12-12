/**
 * Usuário dependente químico atendido pelo CAPS AD.
 */
public class DependenteQuimico extends UsuarioCAPS {

    private String substancia;        // álcool, cocaína, crack etc.
    private String tempoDependencia;  // exemplo: "5 anos"
    private String tratamento;        // psicoterapia, desintoxicação, internação

    public DependenteQuimico() {}

    public DependenteQuimico(
            String nome, String cpf, int idade, String endereco, String telefone,
            String substancia, String tempoDependencia, String tratamento
    ) {
        super(nome, cpf, idade, endereco, telefone);
        this.substancia = substancia;
        this.tempoDependencia = tempoDependencia;
        this.tratamento = tratamento;
    }

    public String getSubstancia() { return substancia; }
    public void setSubstancia(String substancia) { this.substancia = substancia; }

    public String getTempoDependencia() { return tempoDependencia; }
    public void setTempoDependencia(String tempoDependencia) { this.tempoDependencia = tempoDependencia; }

    public String getTratamento() { return tratamento; }
    public void setTratamento(String tratamento) { this.tratamento = tratamento; }

    @Override
    public String toString() {
        return "DependenteQuimico{" + super.toString() +
                ", substancia='" + substancia + '\'' +
                ", tempoDependencia='" + tempoDependencia + '\'' +
                ", tratamento='" + tratamento + '\'' +
                '}';
    }
}
