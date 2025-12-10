package GeneticAlgorithms;

import java.util.*;
 

public class SimpleGA {

    // GA paraméterek
    private final int populationSize;   // populáció mérete
    private final int maxGenerations;   // maximális generációszám
    private final double mutationRate;  // mutáció valószínűsége génenként
    private final double mutationStep;  // mutációs lépés nagysága ( +/- mutationStep )
    private final double crossoverRate; // keresztezés valószínűsége
    private final boolean elitism;      // elitizmus használata (legjobb egyed átvitele)

    // Operátorok és segédobjektumok
    private final Random rand;
    private final SelectionStrategy<RealVectorIndividual> selection;
    private final SurvivalStrategy<RealVectorIndividual> survival;
    private final CrossoverOperator crossoverOp;
    private final TerminationCondition<RealVectorIndividual> termination;

    // CSV log fájlnév (ha null/üres, akkor nincs logolás)
    private final String csvFileName;

    // CSV fejléc (egy soros header a log fájlhoz)
    private static final String CSV_HEADER =
            "G;K;L;MutationRate;CrossoverRate;" +
            "Selection;Survival;Crossover;Elit;Termination;" +
            "Function;Dim;Start;Eredmeny;t";

    //GA konstruktor, minden fontos paraméterrel és stratégiával
    public SimpleGA(int populationSize,
                    int maxGenerations,
                    double mutationRate,
                    double mutationStep,
                    double crossoverRate,
                    boolean elitism,
                    SelectionStrategy<RealVectorIndividual> selection,
                    SurvivalStrategy<RealVectorIndividual> survival,
                    CrossoverOperator crossoverOp,
                    TerminationCondition<RealVectorIndividual> termination,
                    String csvFileName,
                    Random rand) {

        this.populationSize = populationSize;
        this.maxGenerations = maxGenerations;
        this.mutationRate = mutationRate;
        this.mutationStep = mutationStep;
        this.crossoverRate = crossoverRate;
        this.elitism = elitism;
        this.selection = selection;
        this.survival = survival;
        this.crossoverOp = crossoverOp;
        this.termination = termination;
        this.csvFileName = csvFileName;
        this.rand = rand;
    }

    //Objective → fitness konverzió.
    private double objectiveToFitness(double f) {
        return 1.0 / (1.0 + f);
    }

    //Populáció kiértékelése: objectiveValue és fitness mezők kitöltése.
    private void evaluatePopulation(List<RealVectorIndividual> pop, ObjectiveFunction f) {
        for (RealVectorIndividual ind : pop) {
            double val = f.evaluate(ind.genes);
            ind.objectiveValue = val;
            ind.fitness = objectiveToFitness(val);
        }
    }

    //Legjobb egyed lekérése a populációból fitness alapján.
    private RealVectorIndividual getBest(List<RealVectorIndividual> pop) {
        RealVectorIndividual best = pop.get(0);
        for (RealVectorIndividual ind : pop) {
            if (ind.fitness > best.fitness) best = ind;
        }
        return best;
    }

    //Legrosszabb egyed lekérése a populációból fitness alapján.
    private RealVectorIndividual getWorst(List<RealVectorIndividual> pop) {
        RealVectorIndividual worst = pop.get(0);
        for (RealVectorIndividual ind : pop) {
            if (ind.fitness < worst.fitness) worst = ind;
        }
        return worst;
    }

    //Az objektív értékek szórásának kiszámítása a populációban.
    private double objectiveStdDev(List<RealVectorIndividual> pop) {
        int n = pop.size();
        if (n == 0) return 0.0;

        double sum = 0.0;
        for (RealVectorIndividual ind : pop) sum += ind.objectiveValue;
        double mean = sum / n;

        double var = 0.0;
        for (RealVectorIndividual ind : pop) {
            double d = ind.objectiveValue - mean;
            var += d * d;
        }
        var /= n;

        return Math.sqrt(var);
    }

    //A genetikus algoritmus lefuttatása egy adott objektív függvényre.
    public void runGA(ObjectiveFunction f, String runLabel) {

        // Paraméterek kiírása
        System.out.println("====================================================");
        System.out.println("Run: " + runLabel);
        System.out.println("Function: " + f.getClass().getSimpleName());
        System.out.println("PopSize=" + populationSize +
                ", MaxGen=" + maxGenerations +
                ", mutRate=" + mutationRate +
                ", mutStep=" + mutationStep +
                ", crossRate=" + crossoverRate +
                ", elitism=" + elitism);
        System.out.println("Selection=" + selection.getClass().getSimpleName() +
                ", Survival=" + survival.getClass().getSimpleName() +
                ", Crossover=" + crossoverOp.getClass().getSimpleName() +
                ", Termination=" + termination.getClass().getSimpleName());
        System.out.println("----------------------------------------------------");

        long startNano = System.nanoTime();

        // 1) Kezdeti populáció létrehozása véletlen egyedekkel
        List<RealVectorIndividual> pop = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            pop.add(RealVectorIndividual.randomIndividual(f, rand));
        }
        evaluatePopulation(pop, f);

        // Kezdő legjobb egyed elmentése (start állapot)
        RealVectorIndividual startBest = getBest(pop).copy();
        double startBestF = startBest.objectiveValue;

        // Globális legjobb egyed nyilvántartása a teljes futás során
        RealVectorIndividual globalBest = startBest.copy();

        // 2) Generációs ciklus
        for (int gen = 0; gen < maxGenerations; gen++) {

            RealVectorIndividual best = getBest(pop);
            RealVectorIndividual worst = getWorst(pop);

            // Globális legjobb frissítése, ha találtunk jobbat
            if (best.fitness > globalBest.fitness) {
                globalBest = best.copy();
            }

            double bestF = best.objectiveValue;
            double worstF = worst.objectiveValue;

            // Statisztika: átlag és szórás objektív értékekből
            double sum = 0.0;
            for (RealVectorIndividual ind : pop) sum += ind.objectiveValue;
            double mean = sum / pop.size();
            double std = objectiveStdDev(pop);

            // Generáció statisztikáinak kiírása
            System.out.printf(Locale.US,
                    "Gen %3d  best=%.6f  worst=%.6f  mean=%.6f  std=%.6f%n",
                    gen, bestF, worstF, mean, std);

            // 3) Utódok létrehozása
            List<RealVectorIndividual> offspring = new ArrayList<>();

            // Elitizmus: az aktuális legjobb egyedet átvisszük
            if (elitism) {
                offspring.add(best.copy());
            }

            // A többi egyed létrehozása szelekció + crossover + mutáció segítségével
            while (offspring.size() < populationSize) {
                // Szülők kiválasztása
                RealVectorIndividual p1 = selection.select(pop);
                RealVectorIndividual p2 = selection.select(pop);

                // Keresztezés vagy klónozás (crossoverRate alapján)
                RealVectorIndividual child;
                if (rand.nextDouble() < crossoverRate) {
                    child = crossoverOp.crossover(p1, p2);
                } else {
                    child = p1.copy();
                }

                // Mutáció
                mutate(child, f);
                offspring.add(child);
            }

            // Utódok kiértékelése
            evaluatePopulation(offspring, f);

            // Túlélési stratégia: új populáció kiválasztása régi + utódok közül
            pop = survival.selectSurvivors(pop, offspring, populationSize);

            // Terminációs feltétel ellenőrzése (ha van megadva)
            if (termination != null &&
                termination.shouldStop(gen, pop, bestF)) {
                System.out.println("Termination condition met at gen " + gen);
                break;
            }
        }

        long endNano = System.nanoTime();
        double elapsedSec = (endNano - startNano) / 1e9;

        // Globális legjobb eredmény kiírása
        double bestF = globalBest.objectiveValue;
        System.out.println("------------------------");
        System.out.printf(Locale.US, "Best f= %.10f at x=", bestF);
        printVector(globalBest.genes, globalBest.genes.length);
        System.out.println();
        System.out.printf(Locale.US, "Runtime: %.4f s%n", elapsedSec);
        System.out.println();

        // 4) CSV logolás, ha kérve van
        if (csvFileName != null && !csvFileName.isEmpty()) {
            String survivalName = survival.getClass().getSimpleName();
            String selectionName = selection.getClass().getSimpleName();
            String crossoverName = crossoverOp.getClass().getSimpleName();
            String terminationName = termination.getClass().getSimpleName();
            String elitStr = elitism ? "Igen" : "Nem";

            int dim = f.getDimension();
            String funcName = f.getClass().getSimpleName();

            // Kezdő legjobb egyed formázása
            String startVec = vectorParentheses(startBest.genes);
            String startDesc = String.format(Locale.US,
                    "f%s=%.6f", startVec, startBestF);

            // Eredmény (globális legjobb) formázása
            String resultVec = vectorParentheses(globalBest.genes);
            String resultDesc = String.format(Locale.US,
                    "f%s=%.6f", resultVec, bestF);

            // Egy CSV sor felépítése a paraméterekkel és eredményekkel
            String row = String.format(Locale.US,
                    "%d;%d;%.3f;%.3f;%.3f;%s;%s;%s;%s;%s;%s;%d;%s;%s;%.6f",
                    maxGenerations,
                    populationSize,
                    mutationStep,
                    mutationRate,
                    crossoverRate,
                    selectionName,
                    survivalName,
                    crossoverName,
                    elitStr,
                    terminationName,
                    funcName,
                    dim,
                    startDesc,
                    resultDesc,
                    elapsedSec
            );

            // Logolás fájlba
            CsvLogger.log(csvFileName, CSV_HEADER, row);
        }
    }

    //Egyszerű, egyenletes eloszlású gauss nélküli mutáció
    private void mutate(RealVectorIndividual ind, ObjectiveFunction f) {
        double[] lb = f.getLowerBounds();
        double[] ub = f.getUpperBounds();

        for (int i = 0; i < ind.genes.length; i++) {
            if (rand.nextDouble() < mutationRate) {
                double step = (rand.nextDouble() * 2.0 - 1.0) * mutationStep; // [-step, +step]
                ind.genes[i] += step;

                // Tartományra vágás (clamp)
                if (ind.genes[i] < lb[i]) ind.genes[i] = lb[i];
                if (ind.genes[i] > ub[i]) ind.genes[i] = ub[i];
            }
        }
    }

    //Vektor kiírása konzolra szögletes zárójelben, maxShow elemig.
    private void printVector(double[] genes, int maxShow) {
        System.out.print("[");
        int n = genes.length;
        int limit = Math.min(n, maxShow);

        for (int i = 0; i < limit; i++) {
            System.out.printf(Locale.US, "%.5f", genes[i]);
            if (i < limit - 1) System.out.print(", ");
        }
        if (n > maxShow) System.out.print(", ...");
        System.out.print("]");
    }

    //Vektort (x1, x2, ..., xn) formában ad vissza Stringként.
    private String vectorParentheses(double[] genes) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        for (int i = 0; i < genes.length; i++) {
            sb.append(String.format(Locale.US, "%.4f", genes[i]));
            if (i < genes.length - 1) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

}
