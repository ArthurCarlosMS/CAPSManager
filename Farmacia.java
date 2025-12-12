import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Setor Farmácia — gerencia estoque e farmacêutico responsável.
 */
public class Farmacia extends Setor {

    private Farmaceutico responsavel;
    // mapa medicamento -> quantidade
    private Map<String, Integer> estoque;

    public Farmacia() {
        super();
        this.estoque = new HashMap<>();
    }

    public Farmacia(String nome, String descricao, Farmaceutico responsavel) {
        super(nome, descricao, responsavel);
        this.responsavel = responsavel;
        this.estoque = new HashMap<>();
    }

    public Farmaceutico getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Farmaceutico responsavel) {
        this.responsavel = responsavel;
        setCoordenador(responsavel);
    }

    public Map<String, Integer> getEstoque() {
        return estoque;
    }

    public void setEstoque(Map<String, Integer> estoque) {
        this.estoque = estoque;
    }

    public void adicionarMedicamento(String nomeMedicamento, int quantidade) {
        if (nomeMedicamento == null || nomeMedicamento.isBlank() || quantidade <= 0) return;
        estoque.put(nomeMedicamento, estoque.getOrDefault(nomeMedicamento, 0) + quantidade);
    }

    public boolean retirarMedicamento(String nomeMedicamento, int quantidade) {
        if (!estoque.containsKey(nomeMedicamento)) return false;
        int atual = estoque.get(nomeMedicamento);
        if (quantidade <= 0 || quantidade > atual) return false;
        estoque.put(nomeMedicamento, atual - quantidade);
        if (estoque.get(nomeMedicamento) == 0) estoque.remove(nomeMedicamento);
        return true;
    }

    public void listarEstoque() {
        System.out.println("Estoque da Farmácia:");
        if (estoque.isEmpty()) {
            System.out.println(" - estoque vazio");
            return;
        }
        for (Map.Entry<String, Integer> e : estoque.entrySet()) {
            System.out.println(" - " + e.getKey() + " : " + e.getValue());
        }
    }
}
