package GeneticAlgorithms;

import java.util.Arrays;
import java.util.Random;


public class TspIndividual implements HasFitness {

    //A városok sorrendje (TSP útvonal) – permutáció 0..n-1 tartományban.
    int[] tour;

    //Fitness érték (minél nagyobb, annál jobb).
    double fitness;

    //n a városok száma (permutáció hossza)
    public TspIndividual(int n) {
        this.tour = new int[n];
    }

    //Véletlenszerű TSP egyed generálása
    public static TspIndividual randomIndividual(TspInstance inst, Random rand) {
        int n = inst.getCityCount();
        TspIndividual ind = new TspIndividual(n);

        // Kezdetben: [0, 1, 2, ..., n-1]
        for (int i = 0; i < n; i++) ind.tour[i] = i;

        // Korrekt egyenletes permutáció
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int tmp = ind.tour[i];
            ind.tour[i] = ind.tour[j];
            ind.tour[j] = tmp;
        }

        return ind;
    }

    //Mély másolat készítése az egyedről.
    public TspIndividual copy() {
        TspIndividual c = new TspIndividual(tour.length);
        System.arraycopy(this.tour, 0, c.tour, 0, tour.length);
        c.fitness = this.fitness;
        return c;
    }

    //Az útvonal teljes hosszának kiszámítása.
    public double distance(TspInstance inst) {
        return inst.tourLength(tour);
    }

    //Fitness érték kiszámítása: 1/(1 + distance)
    public double computeFitness(TspInstance inst) {
        double d = distance(inst);
        this.fitness = 1.0 / (1.0 + d);
        return this.fitness;
    }

    @Override
    public double getFitness() {
        return fitness;
    }

    @Override
    public String toString() {
        return Arrays.toString(tour);
    }

}
