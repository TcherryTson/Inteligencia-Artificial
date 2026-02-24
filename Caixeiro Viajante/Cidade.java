import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cidade {
    int x;
    int y;
    int id;

    public Cidade(int x, int y, int id) {
        this.x = x;
        this.y = y;
        this.id = id;
    }

    public double calcularDistancia(Cidade destino) {
        return Math.pow(Math.pow(this.x - destino.x, 2) + Math.pow(this.y - destino.y, 2), 0.5);
    }

    public static List<List<Cidade>> gerarPopulacaoInicial(int tamanhoPopulacao, List<Cidade> listaCidades) {
        List<List<Cidade>> populacao = new ArrayList<>();
        for (int i = 0; i < tamanhoPopulacao; i++) {
            List<Cidade> rota = new ArrayList<>(listaCidades);
            Collections.shuffle(rota);
            populacao.add(rota);
        }
        return populacao;
    }

    @Override
    public String toString() {
        return "Cidade " + id;
    }
}