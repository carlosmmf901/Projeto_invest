import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVService {

    public static List<Ativo> lerAtivos(String caminho) {
        List<Ativo> ativos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha = br.readLine(); // pula cabeçalho

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                Ativo ativo = new Ativo(
                        dados[0],
                        dados[1],
                        Double.parseDouble(dados[2]),
                        dados[3]
                );
                ativos.add(ativo);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }

        return ativos;
    }

    public static void salvarHistorico(String caminho, String codigoAtivo) {
        try (FileWriter fw = new FileWriter(caminho, true)) {
            fw.write(codigoAtivo + ";" + java.time.LocalDateTime.now() + "\n");
        } catch (IOException e) {
            System.out.println("Erro ao escrever CSV: " + e.getMessage());
        }
    }
}