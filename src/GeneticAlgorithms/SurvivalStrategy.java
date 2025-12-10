package GeneticAlgorithms;

import java.util.List;

public interface SurvivalStrategy<T extends HasFitness> {
	
	// Kiválasztja a túlélőket a következő generáció számára.
	List<T> selectSurvivors(List<T> currentPop, List<T> offspring, int populationSize);

}
