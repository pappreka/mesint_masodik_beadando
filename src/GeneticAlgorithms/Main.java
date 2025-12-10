package GeneticAlgorithms;

import java.util.Random;


public class Main {

	public static void main(String[] args) {

        // Aktuális working directory kiírása (hogy lásd, hova írja a CSV-ket)
        System.out.println("Working directory = " + System.getProperty("user.dir"));

        // Közös véletlenszám-generátor az összes komponenshez
        Random sharedRand = new Random();

        // Generációszámok
        int[] generations      = {5, 10, 20, 50, 100};

        // Populációméretek
        int[] populationSizes  = {5, 10, 20, 50, 100};

        // Mutációs lépések (step méretek)
        double[] mutationSteps = {0.1, 0.2, 0.5, 1.0, 1.5, 2.0};

        // Szelekciók: roulette + tournament
        @SuppressWarnings("unchecked")
        SelectionStrategy<RealVectorIndividual>[] selections =
                new SelectionStrategy[] {
                        new RouletteSelection<>(sharedRand),
                        new TournamentSelection<>(sharedRand, 3)
                };

        // Túlélési stratégiák: relatív, rang, fitness-rang, diverzitás
        @SuppressWarnings("unchecked")
        SurvivalStrategy<RealVectorIndividual>[] survivals =
                new SurvivalStrategy[] {
                        new RelativeSurvival<>(sharedRand),
                        new RankSurvival<>(sharedRand),
                        new FitnessRankSurvival<>(),
                        new DiversitySurvival()
                };

        // Keresztezések: egy-, két-, többpontos, uniform, path relinking
        CrossoverOperator[] crossovers = new CrossoverOperator[] {
                new OnePointCrossover(sharedRand),
                new TwoPointCrossover(sharedRand),
                new MultiPointCrossover(sharedRand, 3),
                new UniformCrossover(sharedRand),
                new PathRelinkingCrossover(sharedRand)
        };

        // Alap mutációs és keresztezési ráta (globálisan használt értékek)
        double baseMutationRate  = 0.3;
        double baseCrossoverRate = 0.9;

        ObjectiveFunction[] baseFunctions = new ObjectiveFunction[] {
                new Rastrigin2D(),
                new BoothFunction(),
                new LeviFunction()
        };

        // Végigmegyünk az összes 2D-s célfüggvényen
        for (ObjectiveFunction f : baseFunctions) {

            String funcName = f.getClass().getSimpleName();
            String csvFile;

            // Függvényenként külön CSV fájl
            if (f instanceof Rastrigin2D) {
                csvFile = "rastrigin2d.csv";
            } else if (f instanceof BoothFunction) {
                csvFile = "booth.csv";
            } else {
                csvFile = "levi.csv";
            }

            // Teljes paraméterrács bejárása:
            // populációméret × generációszám × mutációs lépés × szelekció × túlélés × elitizmus × crossover × termináció
            for (int popSize : populationSizes) {
                for (int maxGen : generations) {
                    for (double mutStep : mutationSteps) {
                        for (SelectionStrategy<RealVectorIndividual> sel : selections) {
                            for (SurvivalStrategy<RealVectorIndividual> surv : survivals) {
                                for (boolean elitism : new boolean[]{false, true}) {
                                    for (CrossoverOperator cross : crossovers) {

                                        // Leállási feltételek: mindhárom stratégia kipróbálása
                                        @SuppressWarnings("unchecked")
                                        TerminationCondition<RealVectorIndividual>[] terminations =
                                                new TerminationCondition[] {
                                                        // 1) Max generáció
                                                        new MaxGenerationsTermination<RealVectorIndividual>(maxGen),
                                                        // 2) N generáción át nincs javulás
                                                        new NoImprovementTermination<RealVectorIndividual>(50, 1e-6),
                                                        // 3) Populációs konvergencia szórás alapján
                                                        new StdDevTermination(1e-5)
                                                };

                                        for (TerminationCondition<RealVectorIndividual> term : terminations) {

                                            // GA példány létrehozása az aktuális paraméter-kombinációval
                                            SimpleGA ga = new SimpleGA(
                                                    popSize, maxGen,
                                                    baseMutationRate, mutStep,
                                                    baseCrossoverRate, elitism,
                                                    sel, surv, cross,
                                                    term,
                                                    csvFile,
                                                    sharedRand
                                            );

                                            // Címke összeállítása a futás azonosításához (log & konzol)
                                            String label = funcName
                                                    + " pop=" + popSize
                                                    + ", gen=" + maxGen
                                                    + ", mutStep=" + mutStep
                                                    + ", sel=" + sel.getClass().getSimpleName()
                                                    + ", surv=" + surv.getClass().getSimpleName()
                                                    + ", cross=" + cross.getClass().getSimpleName()
                                                    + ", elit=" + elitism
                                                    + ", term=" + term.getClass().getSimpleName();

                                            // GA futtatása az adott beállításokkal
                                            ga.runGA(f, label);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        
        // Vizsgált dimenziók a RastriginND függvénynél
        int[] dims = {3, 4, 5, 10, 100};

        for (int dim : dims) {

            ObjectiveFunction f = new RastriginND(dim);
            String csvFile = "rastrigin_nd.csv";

            for (int popSize : populationSizes) {
                for (int maxGen : generations) {
                    for (double mutStep : mutationSteps) {
                        for (SelectionStrategy<RealVectorIndividual> sel : selections) {
                            for (SurvivalStrategy<RealVectorIndividual> surv : survivals) {
                                for (boolean elitism : new boolean[]{false, true}) {
                                    for (CrossoverOperator cross : crossovers) {

                                        @SuppressWarnings("unchecked")
                                        TerminationCondition<RealVectorIndividual>[] terminations =
                                                new TerminationCondition[] {
                                                        new MaxGenerationsTermination<RealVectorIndividual>(maxGen),
                                                        new NoImprovementTermination<RealVectorIndividual>(50, 1e-6),
                                                        new StdDevTermination(1e-5)
                                                };

                                        for (TerminationCondition<RealVectorIndividual> term : terminations) {

                                            SimpleGA ga = new SimpleGA(
                                                    popSize, maxGen,
                                                    baseMutationRate, mutStep,
                                                    baseCrossoverRate, elitism,
                                                    sel, surv, cross,
                                                    term,
                                                    csvFile,
                                                    sharedRand
                                            );

                                            String label = "RastriginND dim=" + dim
                                                    + " pop=" + popSize
                                                    + ", gen=" + maxGen
                                                    + ", mutStep=" + mutStep
                                                    + ", sel=" + sel.getClass().getSimpleName()
                                                    + ", surv=" + surv.getClass().getSimpleName()
                                                    + ", cross=" + cross.getClass().getSimpleName()
                                                    + ", elit=" + elitism
                                                    + ", term=" + term.getClass().getSimpleName();

                                            ga.runGA(f, label);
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

}
