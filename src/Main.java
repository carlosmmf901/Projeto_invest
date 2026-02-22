import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Ativo> ativos = CSVService.lerAtivos("data/ativos.csv");

        System.out.println("=== ATIVOS DISPONÍVEIS ===");
        for (int i = 0; i < ativos.size(); i++) {
            System.out.println(i + " - " + ativos.get(i));
        }

        System.out.print("\nEscolha um ativo para consultar: ");
        int opcao = scanner.nextInt();

        Ativo ativoEscolhido = ativos.get(opcao);
        System.out.println("\nAtivo consultado:");
        System.out.println(ativoEscolhido);

        CSVService.salvarHistorico(
                "data/historico_consulta.csv",
                ativoEscolhido.getCodigo()
        );

        System.out.println("\nConsulta registrada no histórico.");
        scanner.close();
    }
}