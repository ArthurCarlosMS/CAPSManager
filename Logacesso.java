import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Classe simples para registrar logs de acesso (entrada/saída, ações sensíveis).
 */
public class LogAcesso {

    public enum TipoAcesso { LOGIN, LOGOUT, ACESSO_PRONTUARIO, ALTERACAO_DADOS, OUTRO }

    private Date timestamp;
    private Funcionario funcionario; // quem realizou a ação (pode ser null)
    private UsuarioCAPS usuario;     // se a ação estiver relacionada a um usuário
    private TipoAcesso tipo;
    private String descricao;

    public LogAcesso(Date timestamp, Funcionario funcionario, UsuarioCAPS usuario,
                     TipoAcesso tipo, String descricao) {
        this.timestamp = timestamp != null ? timestamp : new Date();
        this.funcionario = funcionario;
        this.usuario = usuario;
        this.tipo = tipo != null ? tipo : TipoAcesso.OUTRO;
        this.descricao = descricao;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public UsuarioCAPS getUsuario() {
        return usuario;
    }

    public TipoAcesso getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        String who = funcionario != null ? funcionario.getNome() : "Sistema/Anon";
        String whom = usuario != null ? " (Usuário: " + usuario.getNome() + ")" : "";
        return "[" + timestamp + "] " + tipo + " - " + who + whom + " - " + descricao;
    }

    // --- utilitário para manter uma lista de logs em memória ---
    public static class LogService {
        private List<LogAcesso> logs = new ArrayList<>();

        public void registrar(LogAcesso log) {
            if (log != null) logs.add(log);
            System.out.println("Log registrado: " + (log != null ? log.toString() : "null"));
        }

        public List<LogAcesso> getLogs() { return logs; }

        public void imprimirTodos() {
            System.out.println("---- Logs de Acesso ----");
            for (LogAcesso l : logs) {
                System.out.println(l);
            }
        }
    }
}
