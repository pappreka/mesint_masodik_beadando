package GeneticAlgorithms;

import java.util.Random;


public class TspMutation {

    private final Random rand;
    private final double mutationRate;

    //rand véletlenszám-generátor
    //mutationRate a mutáció valószínűsége (0..1)
    public TspMutation(Random rand, double mutationRate) {
        this.rand = rand;
        this.mutationRate = mutationRate;
    }

    //Swap mutáció végrehajtása egy TSP egyeden.
    public void mutate(TspIndividual ind) {

        // Mutáció történik, ha a véletlen szám kisebb a mutációs rátánál
        if (rand.nextDouble() < mutationRate) {

            int n = ind.tour.length;

            // Két véletlenszerű pozíció kiválasztása
            int i = rand.nextInt(n);
            int j = rand.nextInt(n);

            // Városok felcserélése
            int tmp = ind.tour[i];
            ind.tour[i] = ind.tour[j];
            ind.tour[j] = tmp;
        }
    }

}
