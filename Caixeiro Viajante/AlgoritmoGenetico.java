import java.util.*;
import java.util.stream.Collectors;

public class AlgoritmoGenetico {

    public List<Map.Entry<Integer, Double>> rankearRotas(List<List<Cidade>> populacao) {
        Map<Integer, Double> resultadosFitness = new HashMap<>();
        for (int i = 0; i < populacao.size(); i++) {
            resultadosFitness.put(i, new Fitness(populacao.get(i)).getFitness());
        }
        return resultadosFitness.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Double>comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toList());
    }

    public List<Integer> selecao(List<Map.Entry<Integer, Double>> popRanked, int eliteSize) {
        List<Integer> selectionResults = new ArrayList<>();
        double fitnessTotal = popRanked.stream().mapToDouble(Map.Entry::getValue).sum();
        double[] cumPerc = new double[popRanked.size()];
        double somaAcumulada = 0;

        for (int i = 0; i < popRanked.size(); i++) {
            somaAcumulada += popRanked.get(i).getValue();
            cumPerc[i] = 100 * somaAcumulada / fitnessTotal;
        }

        for (int i = 0; i < eliteSize; i++) {
            selectionResults.add(popRanked.get(i).getKey());
        }

        Random random = new Random();
        for (int i = 0; i < popRanked.size() - eliteSize; i++) {
            double pick = 100 * random.nextDouble();
            for (int j = 0; j < popRanked.size(); j++) {
                if (pick <= cumPerc[j]) {
                    selectionResults.add(popRanked.get(j).getKey());
                    break;
                }
            }
        }
        return selectionResults;
    }

    public List<List<Cidade>> criarMatingPool(List<List<Cidade>> populacao, List<Integer> selectionResults) {
        List<List<Cidade>> matingPool = new ArrayList<>();
        for (Integer indice : selectionResults) {
            matingPool.add(populacao.get(indice));
        }
        return matingPool;
    }

    public List<Cidade> procriar(List<Cidade> pai1, List<Cidade> pai2) {
        List<Cidade> filhoP1 = new ArrayList<>();
        Random random = new Random();
        int geneA = random.nextInt(pai1.size());
        int geneB = random.nextInt(pai1.size());

        int inicio = Math.min(geneA, geneB);
        int fim = Math.max(geneA, geneB);

        for (int i = inicio; i < fim; i++) {
            filhoP1.add(pai1.get(i));
        }

        List<Cidade> filhoP2 = pai2.stream()
                .filter(item -> !filhoP1.contains(item))
                .collect(Collectors.toList());

        List<Cidade> filho = new ArrayList<>(filhoP1);
        filho.addAll(filhoP2);
        return filho;
    }

    public List<List<Cidade>> procriarPopulacao(List<List<Cidade>> matingPool, int eliteSize) {
        List<List<Cidade>> filhos = new ArrayList<>();
        int length = matingPool.size() - eliteSize;
        List<List<Cidade>> pool = new ArrayList<>(matingPool);
        Collections.shuffle(pool);

        for (int i = 0; i < eliteSize; i++) {
            filhos.add(matingPool.get(i));
        }

        for (int i = 0; i < length; i++) {
            filhos.add(procriar(pool.get(i), pool.get(pool.size() - i - 1)));
        }
        return filhos;
    }

    public List<Cidade> mutar(List<Cidade> individuo, double taxaMutacao) {
        Random random = new Random();
        for (int i = 0; i < individuo.size(); i++) {
            if (random.nextDouble() < taxaMutacao) {
                int alvo = random.nextInt(individuo.size());
                Cidade c1 = individuo.get(i);
                Cidade c2 = individuo.get(alvo);
                individuo.set(i, c2);
                individuo.set(alvo, c1);
            }
        }
        return individuo;
    }

    public List<List<Cidade>> mutarPopulacao(List<List<Cidade>> populacao, double taxaMutacao) {
        return populacao.stream()
                .map(ind -> mutar(new ArrayList<>(ind), taxaMutacao))
                .collect(Collectors.toList());
    }

    public List<List<Cidade>> proximaGeracao(List<List<Cidade>> atual, int eliteSize, double taxaMutacao) {
        List<Map.Entry<Integer, Double>> ranked = rankearRotas(atual);
        List<Integer> selecionados = selecao(ranked, eliteSize);
        List<List<Cidade>> pool = criarMatingPool(atual, selecionados);
        List<List<Cidade>> filhos = procriarPopulacao(pool, eliteSize);
        return mutarPopulacao(filhos, taxaMutacao);
    }
}