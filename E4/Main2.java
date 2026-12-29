
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main2{
    public static void main(String[] args){
        HashMap<String, Usuario> usuarios = new HashMap<>();

        // 1. Usuarios == 
        Professor pedro = new Professor("Pedro Souza", "pedro@ifpe.edu.br", "p1234", "1234567", "Mestre");
        Professor junior = new Professor("Junior Campos", "junior@ifpe.edu.br", "j1234", "7654321", "Mestre");

        Estudante ana = new Estudante("Ana Lima", "ana@ifpe.edu.br", "a111", "2026001", "LC");
        Estudante caio = new Estudante("Caio Melo", "caio@ifpe.edu.br", "c222", "2026002", "LC");
        Estudante bia = new Estudante("Bia Torres", "bia@ifpe.edu.br", "b333", "2026003", "LC");

        //inserindo no HashMap
        usuarios.put(pedro.getEmail(), pedro);
        usuarios.put(junior.getEmail(), junior);
        usuarios.put(ana.getEmail(), ana);
        usuarios.put(caio.getEmail(), caio);
        usuarios.put(bia.getEmail(), bia);


        //3. Oportunidades
        ArrayList<Oportunidade> oportunidades = new ArrayList<>();

        oportunidades.add(new Monitoria("Monitoria de POO", pedro, "POO"));
        oportunidades.add(new Pesquisa("Pesquisa em IA", 2, junior, 700));
    

        //4. LOGIN
        Scanner sc = new Scanner(System.in);
    
        System.out.println("\n=======================================");
        System.out.println("FAÇA SEU LOGIN");
        System.out.println("---------------------------------------");
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.println("Senha:");
        String senha = sc.nextLine();
        System.out.println("=======================================");               

        if(usuarios.containsKey(email)){

            Usuario u = usuarios.get(email);

            if(u.autenticar(email, senha)){
                //convertendo pra estudante logo na verificação usando switch
                switch (u) {
                    case Estudante estudante:
                        Menu.menuEstudante(oportunidades, estudante);
                        break;
                    case Professor professor:
                        Menu.menuProfessor(oportunidades, professor);
                        break;
                    default:
                        throw new AssertionError();
                }
            }
        } else{System.err.println("Email ou senha incorretos!");}
    }
}
