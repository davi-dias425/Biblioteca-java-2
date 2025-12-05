import java.util.Scanner;

public class appgui {

    public static void mostrarMenu(){

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            if(opcao == 1){
                System.out.print("Título: ");
                String titulo = sc.nextLine();

                System.out.print("Autor: ");
                String autor = sc.nextLine();

                Livro l = new Livro(titulo, autor);
                livrodao.inserir(l);
                System.out.println("Livro cadastrado!");

            } else if(opcao == 2){
                var lista = livrodao.listar();

                System.out.println("\n--- LIVROS ---");
                for(Livro l : lista){
                    System.out.println(l);
                }

            } else if(opcao == 0){
                System.out.println("Saindo...");
                break;

            } else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
