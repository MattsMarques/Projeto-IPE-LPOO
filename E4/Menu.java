import java.util.Scanner;

public class Menu{
    Scanner sc = new Scanner(System.in);

    public String menuLogin(){
        System.out.println("\n=======================================");
        System.out.println("FAÇA SEU LOGIN");
        System.out.println("---------------------------------------");
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.println("Senha:");
        String senha = sc.nextLine();
        System.out.println("=======================================");

        return email + senha;
    }

    public static void menuEstudante(Oportunidade[] oportunidades, Estudante user){
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        int escolhaOp = 0;

        do { 
            System.out.println("\n========================================");
            System.out.println("BEM VINDO(A), " + user.getNome());
            System.out.println("---------- escolha o que deseja ---------");
            System.out.println("| 1 - VER OPORTUNIDADES ABERTAS         |");
            System.out.println("| 2 - INSCREVER-SE                      |");
            System.out.println("| 0 - SAIR                              |");
            System.out.println("=========================================");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Oportunidades abertas...");
                    int cont = 1;
                    for (Oportunidade o : oportunidades) {
                        System.out.print("\n"+ cont +". ");
                        System.out.println(o.resumo());
                        cont++;
                    }
                    break;
                case 2:
                    System.out.print("Escolha o numero da oportunidade");
                    escolhaOp = sc.nextInt();
                    try {
                        oportunidades[escolhaOp-1].inscrever(user);
                        System.out.println("Inscrição concluída!\nInscrito em: "+ oportunidades[escolhaOp-1].getTitulo());
                    } catch (Exception e) {
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        } while (opcao != 0);
    }

    public static void menuProfessor(Oportunidade[] oportunidades, Professor user){
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        System.out.println("\n=======================================");
        System.out.println("BEM VINDO(A), " + user.getNome());
        System.out.println("---------- escolha o que deseja ---------");
        System.out.println("1 - VER INSCRIÇÕES");
        System.out.println("=======================================");

        opcao = sc.nextInt();

        do { 
            switch (opcao) {
                case 1:
                    int cont = 1;
                    for (Oportunidade o : oportunidades) {
                        if (o.getResponsavel().equals(user)){
                            System.out.print("\n"+ cont +". ");
                            System.out.println(o.resumo());
                            cont++;
                            //ta infinito
                        } 
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        } while (opcao != 0);
        //int opcao = sc.nextInt();
    }
}