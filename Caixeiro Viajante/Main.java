import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        int numCidades = 20;
        int tamanhoPopulacao = 100;
        int eliteSize = 20;
        double taxaMutacao = 0.01;
        int geracoes = 500;

        List<Cidade> listaCidades = new ArrayList<>();
        for (int i = 0; i < numCidades; i++) {
            listaCidades.add(new Cidade((int) (Math.random() * 200), (int) (Math.random() * 200), i));
        }

        List<List<Cidade>> populacao = Cidade.gerarPopulacaoInicial(tamanhoPopulacao, listaCidades);

        AlgoritmoGenetico ag = new AlgoritmoGenetico();

        double distanciaInicial = 1 / ag.rankearRotas(populacao).get(0).getValue();
        System.out.printf("Distância Inicial: %.2f%n", distanciaInicial);

        for (int i = 0; i < geracoes; i++) {
            populacao = ag.proximaGeracao(populacao, eliteSize, taxaMutacao);

            if (i % 100 == 0) {
                double melhorDistanciaAtual = 1 / ag.rankearRotas(populacao).get(0).getValue();
                System.out.printf("Geração %d | Melhor Distância: %.2f%n", i, melhorDistanciaAtual);
            }
        }

        List<Map.Entry<Integer, Double>> rankingFinal = ag.rankearRotas(populacao);
        double distanciaFinal = 1 / rankingFinal.get(0).getValue();
        List<Cidade> melhorRota = populacao.get(rankingFinal.get(0).getKey());

        System.out.println("\n--- Resultado Final ---");
        System.out.printf("Distância Final: %.2f%n", distanciaFinal);
        System.out.println("Melhor Rota: " + melhorRota);
    }
}