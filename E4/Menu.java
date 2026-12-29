import java.util.ArrayList;
import java.util.Scanner;

public class Menu{
    public static void menuEstudante(ArrayList<Oportunidade> oportunidades, Estudante user){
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
            
            try {    
                opcao = Integer.parseInt(sc.nextLine()); 
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número inteiro.");
                opcao = 1;
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Oportunidades abertas...");
                    for (int i = 0; i < oportunidades.size(); i++) {
                        System.out.println("\n" + (i+1) + ". " + oportunidades.get(i).resumo());
                    }
                    break;
                case 2:
                    System.out.print("Escolha o numero da oportunidade: ");

                    try {
                        escolhaOp = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Digite apenas um número inteiro.");
                        break;
                    }
                    
                    try {
                        Inscricao i = oportunidades.get(escolhaOp-1).inscrever(user);

                        i.classificar();
                        System.out.println("Inscrição concluída!\nInscrito em: "+ oportunidades.get(escolhaOp-1).getTitulo());
                    } catch (InscricaoDuplicadaException e) {
                        System.out.print("Erro: " + e.getMessage());
                    } catch (VagasEsgotadasException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inexistente. Tente novamente.");
                    break;
            }
        } while (opcao != 0);
    }

    public static void menuProfessor(ArrayList<Oportunidade> oportunidades, Professor user){
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do { 
            System.out.println("\n=======================================");
            System.out.println("BEM VINDO(A), " + user.getNome());
            System.out.println("---------- escolha o que deseja ---------");
            System.out.println("1 - VER INSCRIÇÕES");
            System.out.println("0 - SAIR");
            System.out.println("=======================================");

            try {    
                opcao = Integer.parseInt(sc.nextLine());  
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número inteiro.");
                opcao = 1;
                continue;
            }

            switch (opcao) {
                case 1:
                    for (int i = 0; i < oportunidades.size(); i++) {
                        if (oportunidades.get(i).getResponsavel() == user){
                            System.out.println("\n" + (i+1) + ". " + oportunidades.get(i).resumo());
                        }
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inexistente. Tente novamente.");
                    break;
            }
        } while (opcao != 0);
    }
}