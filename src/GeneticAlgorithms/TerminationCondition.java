package GeneticAlgorithms;

import java.util.List;

public interface TerminationCondition<T extends HasFitness> {
	
	//Meghatározza, hogy le kell-e állítani a GA futását az aktuális állapot alapján.
	boolean shouldStop(int generation, List<T> population, double bestObjective);

}
