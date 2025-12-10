package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;


 //<T> olyan típus, amely rendelkezik fitness értékkel (HasFitness)
public class FitnessRankSurvival<T extends HasFitness> implements SurvivalStrategy<T> {

	@Override
	public List<T> selectSurvivors(List<T> currentPop, List<T> offspring, int populationSize) {
		
        // Jelenlegi populáció + utódok összevonása egy közös listába
		List<T> candidates = new ArrayList<>();
		candidates.addAll(currentPop);
		candidates.addAll(offspring);
		
        // Fitness szerinti rendezés (csökkenő sorrend: legnagyobb fitness az elejére)
        // Double.compare(b, a) → fordított sorrend
		candidates.sort((a, b) -> Double.compare(b.getFitness(), a.getFitness()));
		
        // Ha a teljes jelölthalmaz kisebb vagy egyenlő mint a kívánt populációméret,
        // akkor minden egyed túléli.
		if (candidates.size() <= populationSize) {
			return candidates;
		}
		
        // Egyébként csak az első "populationSize" darab (a legjobbak) maradnak meg.
		return new ArrayList<>(candidates.subList(0, populationSize));
	}

}
