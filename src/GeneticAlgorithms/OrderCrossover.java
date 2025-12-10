package GeneticAlgorithms;

import java.util.Arrays;
import java.util.Random;


public class OrderCrossover implements TspCrossover {

    private final Random rand;

    //@param rand véletlenszám-generátor (reprodukálhatóság miatt)
    public OrderCrossover(Random rand) {
        this.rand = rand;
    }

    @Override
    public TspIndividual crossover(TspIndividual p1, TspIndividual p2) {

        int n = p1.tour.length;
        TspIndividual child = new TspIndividual(n);

        int[] t1 = p1.tour;
        int[] t2 = p2.tour;

        // --- 1) Két vágási pont kijelölése ---
        int c1 = rand.nextInt(n);
        int c2 = rand.nextInt(n);
        if (c1 > c2) {
            int tmp = c1; c1 = c2; c2 = tmp;
        }

        // A gyerek minden pozíciója eleinte üres (–1)
        Arrays.fill(child.tour, -1);

        // --- 2) A p1 rész-szegmens bemásolása ---
        for (int i = c1; i <= c2; i++) {
            child.tour[i] = t1[i];
        }

        // --- 3) A maradék pozíciók feltöltése p2 sorrendje alapján ---
        // Kezdő index: a második vágási pont utáni pozíció
        int curr = (c2 + 1) % n;

        // Végigmegyünk p2 elemein circular módon
        for (int k = 0; k < n; k++) {
            int city = t2[(c2 + 1 + k) % n];

            // Ha a város még nincs a gyerekben → beillesztjük
            if (!contains(child.tour, city)) {

                // Megkeressük a következő üres pozíciót
                while (child.tour[curr] != -1) {
                    curr = (curr + 1) % n;
                }

                child.tour[curr] = city;
                curr = (curr + 1) % n;
            }
        }

        return child;
    }

    //Segédfüggvény: ellenőrzi, hogy egy város már szerepel-e a gyerekben.
    private boolean contains(int[] arr, int v) {
        for (int x : arr) if (x == v) return true;
        return false;
    }

}
