
import java.util.HashMap;
import java.util.Scanner;

public class Main2{
    public static void main(String[] args){
        HashMap<String, Usuario> usuarios = new HashMap<>();
        System.out.println("== 1. Usuarios ==");
        Professor pedro = new Professor("Pedro Souza", "pedro@ifpe.edu.br", "p1234", "1234567", "Mestre");

        Estudante ana = new Estudante("Ana Lima", "ana@ifpe.edu.br", "a111", "2026001", "LC");
        Estudante caio = new Estudante("Caio Melo", "caio@ifpe.edu.br", "c222", "2026002", "LC");
        Estudante bia = new Estudante("Bia Torres", "bia@ifpe.edu.br", "b333", "2026003", "LC");
        //System.out.println(pedro);
        //System.out.println(ana);
        //System.out.println(caio);
        //System.out.println(bia);

        usuarios.put(pedro.getEmail(), pedro);
        usuarios.put(ana.getEmail(), ana);
        usuarios.put(caio.getEmail(), caio);
        usuarios.put(bia.getEmail(), bia);

    
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=======================================");
        System.out.println("FAÇA SEU LOGIN");
        System.out.println("---------------------------------------");
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.println("Senha:");
        String senha = sc.nextLine();
        System.out.println("=======================================");

        //Menu m = new Menu();

        //m.menuLogin();
        
        if(usuarios.containsKey(email)){
            if(usuarios.get(email).autenticar(email, senha)){
                System.out.println("\n=======================================");
                System.out.println("BEM VINDO, " +usuarios.get(email).getNome());
                System.out.println("---------- escolha o que deseja ---------");
                System.out.println("1 - VER OPORTUNIDADES ABERTAS");
                System.out.println("2 - INSCREVER-SE");
                int opcao = sc.nextInt();
                System.out.println("=======================================");

                switch (opcao) {
                    case 1:
                        System.err.println("Oportunidades abertas...");
                        break;
                    case 2:
                        System.out.print("Escolhe");
                        //acho que o aluno pode decidir se quer se inscrever e em qual quer logo na seção que mostra as oprtunidades, faz mais sentido do que ter que voltar e ainda lembrar do numero, ou mostrar tudo dnv.
                    default:
                        throw new AssertionError();
                }
            }
            
        }
        else{
            System.err.println("Usuário não encontrado");
        }

     
    }
}