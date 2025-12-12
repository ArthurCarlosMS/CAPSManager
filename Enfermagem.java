import java.util.ArrayList;
import java.util.List;

/**
 * Setor de Enfermagem — gerencia equipe e atendimentos de enfermagem.
 */
public class Enfermagem extends Setor {

    private Enfermeiro chefe;
    private List<Atendimento> atendimentosEnfermagem;

    public Enfermagem() {
        super();
        this.atendimentosEnfermagem = new ArrayList<>();
    }

    public Enfermagem(String nome, String descricao, Enfermeiro chefe) {
        super(nome, descricao, chefe);
        this.chefe = chefe;
        this.atendimentosEnfermagem = new ArrayList<>();
    }

    public Enfermeiro getChefe() {
        return chefe;
    }

    public void setChefe(Enfermeiro chefe) {
        this.chefe = chefe;
        setCoordenador(chefe);
    }

    public List<Atendimento> getAtendimentosEnfermagem() {
        return atendimentosEnfermagem;
    }

    public void adicionarAtendimento(Atendimento at) {
        if (at != null) {
            atendimentosEnfermagem.add(at);
            // associar atendimento ao funcionário/usuário se necessário
            try { at.getFuncionario(); } catch (Exception ignored) {}
        }
    }

    public void historicoAtendimentos() {
        System.out.println("Histórico de atendimentos do setor Enfermagem:");
        for (Atendimento a : atendimentosEnfermagem) {
            System.out.println("- " + a.getData() + " | " + a.getDescricao() +
                    " | Prof.: " + (a.getFuncionario() != null ? a.getFuncionario().getNome() : "N/D"));
        }
    }
}
