import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cadastro cd = new Cadastro();
        int value;
        String login, senha;


        do {
            System.out.println("====MENU====");
            System.out.println("[1] - Fazer cadastro");
            System.out.println("[0] - Sair");
            System.out.print("Escolha uma opção: ");
            value = sc.nextInt();

            switch (value){
                case 1:
                    System.out.println("=============================");
                    System.out.print("Digite o nome de usuário: ");
                    cd.setLogin(login = sc.nextLine());
                    sc.next();

                    System.out.print("Digite a senha: ");
                    cd.setSenha(senha = sc.next());

                    System.out.println("Registro criado com sucesso!");
                    System.out.println("=============================");
            }

        }while(value != 0);
        System.out.println("Saindo..");
    }
}
