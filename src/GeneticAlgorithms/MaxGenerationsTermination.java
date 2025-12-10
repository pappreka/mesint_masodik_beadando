package GeneticAlgorithms;

import java.util.List;


//<T> a populáció egyedtípusa (HasFitness-t kell implementálnia)
public class MaxGenerationsTermination<T extends HasFitness> implements TerminationCondition<T> {
	
	private final int maxGenerations;  // legnagyobb engedélyezett generációszám

	//maxGenerations az algoritmus legfeljebb idáig fusson
	public MaxGenerationsTermination(int maxGenerations) {
		this.maxGenerations = maxGenerations;
	}

	@Override
	public boolean shouldStop(int generation, List<T> population, double bestObjective) {
        // Leállás akkor, ha elértük vagy túlléptük a maximum generációt
		return generation >= maxGenerations - 1;
	}

}
