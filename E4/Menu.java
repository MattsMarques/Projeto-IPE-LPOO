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
}