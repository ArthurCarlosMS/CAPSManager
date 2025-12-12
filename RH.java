import java.util.ArrayList;

/**
 * Setor específico de Recursos Humanos.
 */
public class RH extends Setor {

    private AssistenteSocial responsavel;
    private ArrayList<String> registrosTreinamento;
    private ArrayList<String> politicasInternas;

    public RH() {
        super();
        this.registrosTreinamento = new ArrayList<>();
        this.politicasInternas = new ArrayList<>();
    }

    public RH(String nome, String descricao, AssistenteSocial responsavel) {
        super(nome, descricao, responsavel);
        this.responsavel = responsavel;
        this.registrosTreinamento = new ArrayList<>();
        this.politicasInternas = new ArrayList<>();
    }

    public AssistenteSocial getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(AssistenteSocial responsavel) {
        this.responsavel = responsavel;
        setCoordenador(responsavel);
    }

    public ArrayList<String> getRegistrosTreinamento() {
        return registrosTreinamento;
    }

    public void setRegistrosTreinamento(ArrayList<String> registrosTreinamento) {
        this.registrosTreinamento = registrosTreinamento;
    }

    public ArrayList<String> getPoliticasInternas() {
        return politicasInternas;
    }

    public void setPoliticasInternas(ArrayList<String> politicasInternas) {
        this.politicasInternas = politicasInternas;
    }

    public void registrarTreinamento(String registro) {
        if (registro != null && !registro.isBlank()) registrosTreinamento.add(registro);
    }

    public void adicionarPolitica(String politica) {
        if (politica != null && !politica.isBlank()) politicas
