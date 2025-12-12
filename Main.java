import java.util.Date;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n===== SISTEMA CAPS MANAGER — INICIALIZAÇÃO =====\n");

        // -------------------------------------------------------
        // 1) Criar Funcionários
        // -------------------------------------------------------
        AssistenteSocial as1 = new AssistenteSocial(
                "Marina Costa", "12345678911", 3200,
                "CRESS-2323", "Apoio psicossocial"
        );

        Psicologo ps1 = new Psicologo(
                "Thiago Melo", "98765432100", 4500,
                "CRP-5544", "TCC, Psicanálise"
        );

        Psiquiatra pq1 = new Psiquiatra(
                "Dr. Roberto", "11122233344", 9000,
                "CRM-6655", "Psiquiatria Clínica"
        );

        Enfermeiro enf1 = new Enfermeiro(
                "Juliana Brito", "22113344556", 3100,
                "COREN-8899", "Supervisão"
        );

        Farmaceutico far1 = new Farmaceutico(
                "Carlos Silva", "55667788990", 3800,
                "CRF-1020", "Farmácia Clínica"
        );

        Terapeuta tp1 = new Terapeuta(
                "Ana Torres", "66554433221", 3000,
                "Terapia Ocupacional", 40
        );

        // -------------------------------------------------------
        // 2) Criar Setores
        // -------------------------------------------------------
        RH setorRH = new RH("RH", "Gestão de Pessoas", as1);
        Enfermagem setorEnfermagem = new Enfermagem("Enfermagem", "Cuidados gerais", enf1);
        Farmacia setorFarmacia = new Farmacia("Farmácia", "Distribuição de medicamentos", far1);

        Setor setorGeral = new Setor("Geral", "Atendimento psicossocial", ps1);

        // -------------------------------------------------------
        // 3) Criar CAPS
        // -------------------------------------------------------
        CAPS caps = new CAPS("CAPS Campina Grande", setorGeral);

        caps.adicionarFuncionario(as1);
        caps.adicionarFuncionario(ps1);
        caps.adicionarFuncionario(pq1);
        caps.adicionarFuncionario(enf1);
        caps.adicionarFuncionario(far1);
        caps.adicionarFuncionario(tp1);

        // -------------------------------------------------------
        // 4) Criar Usuários
        // -------------------------------------------------------
        DependenteQuimico u1 = new DependenteQuimico(
                "Lucas Pereira", "10101010101", 29,
                "Rua A, 120", "99999-0001",
                "Álcool", "4 anos", "Psicoterapia + Desintoxicação"
        );

        PessoaComTranstorno u2 = new PessoaComTranstorno(
                "Maria Silva", "20202020202", 34,
                "Rua B, 45", "99999-0002",
                "Ansiedade Generalizada", "Psicoterapia"
        );

        caps.adicionarUsuario(u1);
        caps.adicionarUsuario(u2);

        // -------------------------------------------------------
        // 5) Criar Prontuários
        // -------------------------------------------------------
        Prontuario p1 = new Prontuario(u1);
        Prontuario p2 = new Prontuario(u2);

        u1.setProntuario(p1);
        u2.setProntuario(p2);

        caps.adicionarProntuario(p1);
        caps.adicionarProntuario(p2);

        // -------------------------------------------------------
        // 6) Criar Agenda
        // -------------------------------------------------------
        Agenda ag1 = new Agenda(new Date(), "09:00", ps1);
        Agenda ag2 = new Agenda(new Date(), "14:00", pq1);

        // -------------------------------------------------------
        // 7) Criar Atendimentos
        // -------------------------------------------------------
        Atendimento at1 = new Atendimento(
                new Date(), "Sessão de psicoterapia", ps1, u1
        );

        Atendimento at2 = new Atendimento(
                new Date(), "Avaliação psiquiátrica", pq1, u2
        );

        p1.adicionarAtendimento(at1);
        p2.adicionarAtendimento(at2);

        u1.registrarAtendimento(at1);
        u2.registrarAtendimento(at2);

        ps1.getAtendimentos().add(at1);
        pq1.getAtendimentos().add(at2);

        // registrar também no setor de enfermagem (exemplo)
        setorEnfermagem.adicionarAtendimento(at1);

        // -------------------------------------------------------
        // 8) Farmácia — estoque
        // -------------------------------------------------------
        setorFarmacia.adicionarMedicamento("Diazepam 10mg", 50);
        setorFarmacia.adicionarMedicamento("Risperidona 2mg", 30);
        setorFarmacia.retirarMedicamento("Diazepam 10mg", 10);

        // -------------------------------------------------------
        // 9) Registro de Logs
        // -------------------------------------------------------
        LogAcesso.LogService logs = new LogAcesso.LogService();

        logs.registrar(new LogAcesso(
                new Date(), ps1, u1,
                LogAcesso.TipoAcesso.ACESSO_PRONTUARIO,
                "Psicólogo acessou o prontuário do usuário."
        ));

        logs.registrar(new LogAcesso(
                new Date(), far1, null,
                LogAcesso.TipoAcesso.OUTRO,
                "Farmacêutico atualizou estoque."
        ));

        logs.registrar(new LogAcesso(
                new Date(), pq1, u2,
                LogAcesso.TipoAcesso.ACESSO_PRONTUARIO,
                "Psiquiatra realizou avaliação."
        ));

        // -------------------------------------------------------
        // 10) Exibir informações
        // -------------------------------------------------------
        System.out.println("\n=== FUNCIONÁRIOS DO CAPS ===");
        caps.exibirFuncionarios();

        System.out.println("\n=== USUÁRIOS ===");
        caps.exibirUsuarios();

        System.out.println("\n=== PRONTUÁRIOS ===");
        caps.exibirProntuarios();

        System.out.println("\n=== ESTOQUE DA FARMÁCIA ===");
        setorFarmacia.listarEstoque();

        System.out.println("\n=== HISTÓRICO DE ENFERMAGEM ===");
        setorEnfermagem.historicoAtendimentos();

        System.out.println("\n=== LOGS DE ACESSO ===");
        logs.imprimirTodos();

        System.out.println("\n===== SISTEMA FINALIZADO =====\n");
    }
}
