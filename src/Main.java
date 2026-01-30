import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Diario diary = new Diario();
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Adicionar nova atividade");
            System.out.println("2. Listar todas as atividades");
            System.out.println("3. Listar atividades ordenadas pela nota");
            System.out.println("4. Pesquisar atividades por tag");
            System.out.println("5. Sair do programa");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Descrição da atividade: ");
                    String description = scanner.nextLine();

                    System.out.print("Nota da atividade: ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine();

                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota tem que estar entre 0 e 10!");
                        break;
                    }

                    diary.addActivity(description,nota);
                    break;
                case 2:
                    System.out.println("\n📋 Lista de atividades:");
                    diary.listOfActivities();
                    break;

                case 3:
                    System.out.println("\n⭐ Atividades ordenadas pela nota:");
                    if (diary.isEmpty()) {
                        throw new IllegalStateException("Não há atividades cadastradas.");
                    }
                    for (tradeFairActivities a : diary.listOrderedByGrade()) {
                        System.out.println(a);
                    }
                    break;

                case 4:
                    System.out.print("Digite a tag para pesquisa: ");
                    int searchTag = scanner.nextInt();
                    diary.searchByTag(searchTag);
                    break;

                case 5:
                    System.out.println("👋 Programa encerrado.");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }
        }

        scanner.close();
    }
}