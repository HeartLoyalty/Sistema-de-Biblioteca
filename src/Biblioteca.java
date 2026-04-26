import java.util.ArrayList;
import java.util.Scanner;
public class Biblioteca {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        ArrayList<Livro> livros = new ArrayList<>();
        Servicos servicos = new Servicos();
        boolean parar = false;
        int id_livro = 1;
        int id;


        do {
        int opcao = servicos.opcao();

        switch (opcao){
            case 1:
                livros.add(servicos.adicionarLivro(id_livro));
                id_livro ++;
                break;
            case 2:
                servicos.listarLivros(livros);
                break;
            case 3:
                System.out.println("Digite o id do livro que deseja emprestar:  ");
                id = read.nextInt();
                servicos.emprestarLivro(livros,id);
                break;
            case 4:
                System.out.println("Digite o id do livro de deseja devolver");
                id = read.nextInt();
                servicos.devolverLivro(livros, id);
                break;
            case 5:
                System.out.println("Digite o id do livro que deseja remover: ");
                id = read.nextInt();
                servicos.removerLivro(livros, id);
                break;
            case 6:
                parar = true;
                System.out.println("Encerrando....");
                break;
        }
        }while (!parar);

    }
}
