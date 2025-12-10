package GeneticAlgorithms;

import java.util.Random;


public class TspMain {

    public static void main(String[] args) {

        // Megnézzük, hová fogja írni a CSV fájlt
        System.out.println("Working directory = " + System.getProperty("user.dir"));

        // Véletlen TSP példány generálása

        int n = 20;                         // városok száma
        double[][] dist = new double[n][n]; // távolságmátrix
        Random sharedRand = new Random();

        // Szimmetrikus, pozitív távolságok generálása [1, 100] intervallumból
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double d = 1 + sharedRand.nextInt(100);
                dist[i][j] = d;
                dist[j][i] = d;
            }
        }

        // TSP példány létrehozása a generált távolságmátrixból
        TspInstance inst = new TspInstance(dist);

        // Paraméterrács (grid) definiálása

        int[] generations      = {50, 100, 200};       // max generációk
        int[] populationSizes  = {20, 50, 100};        // populációméretek
        double[] mutationRates  = {0.1, 0.3};          // mutációs ráták
        double[] crossoverRates = {0.7, 0.9};          // keresztezési ráták

        // Szelekciós stratégiák: rulett + torna
        @SuppressWarnings("unchecked")
        SelectionStrategy<TspIndividual>[] selections =
                new SelectionStrategy[] {
                        new RouletteSelection<>(sharedRand),
                        new TournamentSelection<>(sharedRand, 3)
                };

        // Túlélési stratégia: fitness-rang alapú (elitista jellegű)
        @SuppressWarnings("unchecked")
        SurvivalStrategy<TspIndividual>[] survivals =
                new SurvivalStrategy[] {
                        new FitnessRankSurvival<>()
                };

        // Keresztezés: Order Crossover (OX) TSP-hez
        TspCrossover[] crossovers = new TspCrossover[] {
                new OrderCrossover(sharedRand)
        };

        // CSV fájl neve, ahova a futások eredményei kerülnek
        String csvFile = "tsp_random.csv";

        // Minden paraméter-kombináció végigfuttatása

        for (int popSize : populationSizes) {
            for (int maxGen : generations) {
                for (double mutRate : mutationRates) {
                    for (double crossRate : crossoverRates) {
                        for (SelectionStrategy<TspIndividual> sel : selections) {
                            for (SurvivalStrategy<TspIndividual> surv : survivals) {
                                for (TspCrossover cross : crossovers) {
                                    for (boolean elitism : new boolean[]{false, true}) {

                                        // Leállási feltétel: maximum generáció
                                        TerminationCondition<TspIndividual> term =
                                                new MaxGenerationsTermination<>(maxGen);

                                        // TSP GA példány létrehozása az aktuális paraméterekkel
                                        TspGA ga = new TspGA(
                                                inst,
                                                popSize,
                                                maxGen,
                                                crossRate,
                                                mutRate,
                                                elitism,
                                                sel,
                                                surv,
                                                term,
                                                cross,
                                                csvFile,
                                                sharedRand
                                        );

                                        // Futás címkéje – később a konzolban/CSV-ben is látszik
                                        String label = "TSP "
                                                + "pop=" + popSize
                                                + ", gen=" + maxGen
                                                + ", mutRate=" + mutRate
                                                + ", crossRate=" + crossRate
                                                + ", sel=" + sel.getClass().getSimpleName()
                                                + ", surv=" + surv.getClass().getSimpleName()
                                                + ", cross=" + cross.getClass().getSimpleName()
                                                + ", elit=" + elitism;

                                        // GA futtatása
                                        ga.run(label);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

}
