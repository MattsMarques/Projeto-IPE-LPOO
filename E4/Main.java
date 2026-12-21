// Projeto IPE - E3
public class Main {
    public static void main(String[] args) {
        System.out.println("== 1. Usuarios ==");
        Professor pedro = new Professor("Pedro Souza", "pedro@ifpe.edu.br", "p1234", "1234567", "Mestre");

        Estudante ana = new Estudante("Ana Lima", "ana@ifpe.edu.br", "a111", "2026001", "LC");
        Estudante caio = new Estudante("Caio Melo", "caio@ifpe.edu.br", "c222", "2026002", "LC");
        Estudante bia = new Estudante("Bia Torres", "bia@ifpe.edu.br", "b333", "2026003", "LC");
        System.out.println(pedro);
        System.out.println(ana);
        System.out.println(caio);
        System.out.println(bia);

        System.out.println();
        System.out.println("== 2. Autenticacao ==");
        System.out.println("Senha certa: " + ana.autenticar("ana@ifpe.edu.br", "a111"));
        System.out.println("Senha errada: " + ana.autenticar("ana@ifpe.edu.br", "0000"));
        System.out.println("E-mail em maiusculas: " + ana.autenticar("ANA@IFPE.EDU.BR", "a111"));

        System.out.println();
        System.out.println("== 3. Uma vaga, tres inscricoes ==");
        Monitoria monitoria = new Monitoria("Monitoria de LPOO", 1, pedro, "LPOO");
        Inscricao i1 = monitoria.inscrever(ana);
        Inscricao i2 = monitoria.inscrever(caio);
        Inscricao i3 = monitoria.inscrever(bia);

        try {
            System.out.println("Classificar Ana: " + i1.classificar());
            System.out.println(i1);
        } catch (VagasEsgotadasException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("Classificar Caio: " + i2.classificar());
            System.out.println(i2);
        } catch (VagasEsgotadasException e) {
            System.out.println("Erro: " + e.getMessage());
            i2.desclassificar();
            System.out.println(i2);
        }
        System.out.println("O programa segue normalmente depois da VagasEsgotadasException.");

        System.out.println(monitoria);

        System.out.println();
        System.out.println("== 4. Depois de encerrar ==");
        monitoria.encerrar();
        System.out.println("Nova inscricao: " + monitoria.inscrever(caio));

        System.out.println();
        System.out.println("== 5. Polimorfismo: Oportunidade[] ==");
        Oportunidade[] oportunidades = {
            new Monitoria("Monitoria de POO", pedro, "POO"),
            new Pesquisa("Pesquisa em IA", 2, pedro, 700)
        };
        for (Oportunidade o : oportunidades) {
            System.out.println(o);
            System.out.println("Carga horaria semanal: " + o.cargaHorariaSemanal() + "h");
        }

        System.out.println();
        System.out.println("== 6. Interface: Resumivel[] ==");
        Resumivel[] resumiveis = { ana, oportunidades[0], oportunidades[1] };
        for (Resumivel r : resumiveis) {
            System.out.println(r.resumo());
        }

        System.out.println();
        System.out.println("== 7. ArrayList: lista de inscricoes ==");
        monitoria.listarInscricoes();
        System.out.println();
        System.out.println(monitoria.resumo());

        System.out.println();
        System.out.println("== 8. IllegalArgumentException: vagas 0 ==");
        try {
            Monitoria invalida = new Monitoria("Monitoria invalida", 0, pedro, "LPOO");
            System.out.println(invalida);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("O programa segue normalmente depois da IllegalArgumentException.");

        System.out.println();
        System.out.println("== 9. IllegalArgumentException: e-mail sem @ ==");
        try {
            Estudante invalido = new Estudante("Leo Reis", "leo.ifpe.edu.br", "l444", "2026004", "LC");
            System.out.println(invalido);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("O programa segue normalmente depois da IllegalArgumentException.");
    }
}
