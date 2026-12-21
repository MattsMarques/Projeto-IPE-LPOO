
import java.util.HashMap;
import java.util.Scanner;

public class Menu{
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

        System.out.println("=======================================");
        System.out.println("FAÇA SEU LOGIN");
        System.out.println("---------------------------------------");
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.println("Senha:");
        String senha = sc.nextLine();
        System.out.println("=======================================");


        if(usuarios.containsKey(email)){
            System.out.println(usuarios.get(email).autenticar(email, senha));
        }
    }
}