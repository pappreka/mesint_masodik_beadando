package GeneticAlgorithms;

import java.util.List;

public interface SelectionStrategy<T extends HasFitness> {

	// Kiválaszt egy szülő jelöltet a populációból.
	T select(List<T> population);

}
