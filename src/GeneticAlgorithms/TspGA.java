package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;


public class TspGA {

    // GA paraméterek
    private final int POP_SIZE;          // populációméret
    private final int MAX_GEN;           // maximális generációszám
    private final double CROSSOVER_RATE; // keresztezés valószínűsége
    private final double MUTATION_RATE;  // mutáció valószínűsége
    private final boolean elitism;       // elitizmus engedélyezése (legjobb egyed átvitele)

    private final Random rand;
    private final TspInstance instance;  // konkrét TSP példány (távolságmátrix)

    // GA komponensek TSP-re specializálva
    private final SelectionStrategy<TspIndividual> selection;
    private final SurvivalStrategy<TspIndividual> survival;
    private final TerminationCondition<TspIndividual> termination;
    private final TspCrossover crossover;
    private final TspMutation mutation;

    // CSV logolás
    private final String csvFileName;

    // CSV fejléc – TSP futásokhoz
    private static final String CSV_HEADER =
            "G;K;MutationRate;CrossoverRate;" +
            "Selection;Survival;Crossover;Elit;Termination;" +
            "Cities;StartLen;BestLen;t";

    //TSP genetikus algoritmus konstruktor.
    public TspGA(TspInstance instance,
                 int popSize,
                 int maxGen,
                 double crossoverRate,
                 double mutationRate,
                 boolean elitism,
                 SelectionStrategy<TspIndividual> selection,
                 SurvivalStrategy<TspIndividual> survival,
                 TerminationCondition<TspIndividual> termination,
                 TspCrossover crossover,
                 String csvFileName,
                 Random rand) {

        this.instance = instance;
        this.POP_SIZE = popSize;
        this.MAX_GEN = maxGen;
        this.CROSSOVER_RATE = crossoverRate;
        this.MUTATION_RATE = mutationRate;
        this.elitism = elitism;
        this.selection = selection;
        this.survival = survival;
        this.termination = termination;
        this.crossover = crossover;
        this.csvFileName = csvFileName;
        this.rand = rand;

        // Mutációs operátor példányosítása
        this.mutation = new TspMutation(rand, mutationRate);
    }

    //A TSP genetikus algoritmus futtatása.
    public void run(String runLabel) {

        System.out.println("====================================================");
        System.out.println("TSP run: " + runLabel);
        System.out.println("PopSize=" + POP_SIZE +
                ", MaxGen=" + MAX_GEN +
                ", mutRate=" + MUTATION_RATE +
                ", crossRate=" + CROSSOVER_RATE +
                ", elitism=" + elitism);
        System.out.println("Selection=" + selection.getClass().getSimpleName() +
                ", Survival=" + survival.getClass().getSimpleName() +
                ", Crossover=" + crossover.getClass().getSimpleName() +
                ", Termination=" + termination.getClass().getSimpleName());
        System.out.println("----------------------------------------------------");

        long startNano = System.nanoTime();

        // 1) Kezdeti populáció: véletlen permutációk
        List<TspIndividual> pop = new ArrayList<>();
        for (int i = 0; i < POP_SIZE; i++) {
            TspIndividual ind = TspIndividual.randomIndividual(instance, rand);
            ind.computeFitness(instance);  // fitness = 1 / (1 + tourLength)
            pop.add(ind);
        }

        // Kezdő legjobb egyed (csak statisztikához/CSV-hez)
        TspIndividual startBest = getBest(pop).copy();
        double startBestLen = tourLength(startBest);

        // Globális legjobb egyed a teljes futás során
        TspIndividual globalBest = startBest.copy();

        // 2) Generációs ciklus
        for (int gen = 0; gen < MAX_GEN; gen++) {

            TspIndividual best = getBest(pop);
            double bestLen = tourLength(best);

            // Globális legjobb frissítése
            if (best.getFitness() > globalBest.getFitness()) {
                globalBest = best.copy();
            }

            // Időnként (20 generációnként, illetve utolsó generációnál) kiírjuk az aktuális legjobbat
            if (gen % 20 == 0 || gen == MAX_GEN - 1) {
                System.out.printf(Locale.US,
                        "Gen %3d  best len= %.4f  tour=%s%n",
                        gen, bestLen, best.toString());
            }

            // 3) Utódpopuláció létrehozása
            List<TspIndividual> offspring = new ArrayList<>();

            // Elitizmus: a legjobb egyedet átvisszük változtatás nélkül
            if (elitism) {
                offspring.add(best.copy());
            }

            // További egyedek: szelekció + crossover + mutáció
            while (offspring.size() < POP_SIZE) {
                // Szülők kiválasztása
                TspIndividual p1 = selection.select(pop);
                TspIndividual p2 = selection.select(pop);

                // Keresztezés (TspCrossover) vagy klónozás
                TspIndividual child;
                if (rand.nextDouble() < CROSSOVER_RATE) {
                    child = crossover.crossover(p1, p2);
                } else {
                    child = p1.copy();
                }

                // Mutáció (swap)
                mutation.mutate(child);

                // Fitness újraszámítása
                child.computeFitness(instance);

                offspring.add(child);
            }

            // 4) Túlélési stratégia: régi + utód populációból új populáció kiválasztása
            pop = survival.selectSurvivors(pop, offspring, POP_SIZE);

            // Terminációs feltétel ellenőrzése (bestLen az aktuális generáció legjobb útvonala)
            if (termination != null &&
                termination.shouldStop(gen, pop, bestLen)) {
                System.out.println("Termination condition met at gen " + gen);
                break;
            }
        }

        long endNano = System.nanoTime();
        double elapsedSec = (endNano - startNano) / 1e9;

        // Globális legjobb útvonal kiírása
        double bestLen = tourLength(globalBest);
        System.out.println("------------------------");
        System.out.printf(Locale.US, "Best tour length = %.6f%n", bestLen);
        System.out.println("Best tour = " + globalBest.toString());
        System.out.printf(Locale.US, "Runtime: %.4f s%n", elapsedSec);
        System.out.println();

        // 5) CSV logolás (ha van megadott fájlnév)
        if (csvFileName != null && !csvFileName.isEmpty()) {
            String selectionName   = selection.getClass().getSimpleName();
            String survivalName    = survival.getClass().getSimpleName();
            String crossoverName   = crossover.getClass().getSimpleName();
            String terminationName = termination.getClass().getSimpleName();
            String elitStr         = elitism ? "Igen" : "Nem";

            int cities = instance.getCityCount();

            // Egy sor felépítése a CSV-hez
            String row = String.format(
                    java.util.Locale.US,
                    "%d;%d;%.3f;%.3f;%s;%s;%s;%s;%s;%d;%.6f;%.6f;%.6f",
                    MAX_GEN,         // G
                    POP_SIZE,        // K
                    MUTATION_RATE,
                    CROSSOVER_RATE,
                    selectionName,
                    survivalName,
                    crossoverName,
                    elitStr,
                    terminationName,
                    cities,
                    startBestLen,    // StartLen  (kezdeti legjobb út hossza)
                    bestLen,         // BestLen   (globális legjobb út hossza)
                    elapsedSec       // t         (futási idő másodpercben)
            );

            // Csak ellenőrzésképp – konzolon is látható a kész CSV sor
            System.out.println("CSV row: " + row);

            CsvLogger.log(csvFileName, CSV_HEADER, row);
        }
    }

    //Legjobb TSP egyed kiválasztása a populációból fitness alapján.
    private TspIndividual getBest(List<TspIndividual> pop) {
        TspIndividual best = pop.get(0);
        for (TspIndividual ind : pop) {
            if (ind.getFitness() > best.getFitness()) best = ind;
        }
        return best;
    }

    //Egy TSP egyed útvonalhosszának kiszámítása az aktuális TspInstance alapján.
    private double tourLength(TspIndividual ind) {
        return instance.tourLength(ind.tour);
    }

}
