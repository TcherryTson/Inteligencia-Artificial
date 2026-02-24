import java.util.List;

public class Fitness {
    private List<Cidade> rota;
    private double distanciaTotal = 0;
    private double fitness = 0.0;

    public Fitness(List<Cidade> rota) {
        this.rota = rota;
    }

    public double calcularDistanciaDaRota() {
        if (this.distanciaTotal == 0) {
            double distanciaPercurso = 0;
            for (int i = 0; i < this.rota.size(); i++) {
                Cidade cidadeOrigem = this.rota.get(i);
                Cidade cidadeDestino = (i + 1 < this.rota.size()) ? this.rota.get(i + 1) : this.rota.get(0);
                distanciaPercurso += cidadeOrigem.calcularDistancia(cidadeDestino);
            }
            this.distanciaTotal = distanciaPercurso;
        }
        return this.distanciaTotal;
    }

    public double getFitness() {
        if (this.fitness == 0) {
            double dist = calcularDistanciaDaRota();
            this.fitness = (dist == 0) ? 0 : 1 / dist;
        }
        return this.fitness;
    }
}