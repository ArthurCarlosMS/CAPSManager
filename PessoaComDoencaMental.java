public class PessoaComDoencaMental extends UsuarioCAPS {

    private String tipoDoencaMental;

    public PessoaComDoencaMental(String nome, String endereco, String telefone,
                                 String tipoDoencaMental) {
        super(nome, endereco, telefone);
        this.tipoDoencaMental = tipoDoencaMental;
    }

    public String getTipoDoencaMental() {
        return tipoDoencaMental;
    }

    public void setTipoDoencaMental(String tipoDoencaMental) {
        this.tipoDoencaMental = tipoDoencaMental;
    }

    @Override
    public String getDescricao() {
        return "Pessoa com Doença Mental";
    }
}
