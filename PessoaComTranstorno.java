/**
 * Usuário do CAPS — pessoa com transtorno mental.
 */
public class PessoaComTranstorno extends UsuarioCAPS {

    private String tipoTranstorno;        // exemplo: Ansiedade, Depressão
    private String tratamentoRecomendado; // exemplo: psicoterapia, medicamento

    public PessoaComTranstorno() {}

    public PessoaComTranstorno(
            String nome, String cpf, int idade, String endereco, String telefone,
            String tipoTranstorno, String tratamentoRecomendado
    ) {
        super(nome, cpf, idade, endereco, telefone);
        this.tipoTranstorno = tipoTranstorno;
        this.tratamentoRecomendado = tratamentoRecomendado;
    }

    public String getTipoTranstorno() { return tipoTranstorno; }
    public void setTipoTranstorno(String tipoTranstorno) { this.tipoTranstorno = tipoTranstorno; }

    public String getTratamentoRecomendado() { return tratamentoRecomendado; }
    public void setTratamentoRecomendado(String tratamentoRecomendado) {
        this.tratamentoRecomendado = tratamentoRecomendado;
    }

    @Override
    public String toString() {
        return "PessoaComTranstorno{" + super.toString() +
                ", tipoTranstorno='" + tipoTranstorno + '\'' +
                ", tratamentoRecomendado='" + tratamentoRecomendado + '\'' +
                '}';
    }
}
