package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;


public class DiversitySurvival implements SurvivalStrategy<RealVectorIndividual> {

	@Override
	public List<RealVectorIndividual> selectSurvivors(
			List<RealVectorIndividual> currentPop,
			List<RealVectorIndividual> offspring,
			int populationSize) {
		
        // Jelöltek összevonása
		List<RealVectorIndividual> candidates = new ArrayList<>();
		candidates.addAll(currentPop);
		candidates.addAll(offspring);
		
        // Rendezés fitness szerint — nagyobb fitness előnyt élvez
		candidates.sort((a, b) -> Double.compare(b.getFitness(), a.getFitness()));
		
        // Túlélők listája
		List<RealVectorIndividual> survivors = new ArrayList<>();
		
        // 1) Elitizmus: a legjobb egyed mindenképp túlél
		survivors.add(candidates.get(0));
		candidates.remove(0);
		
        // 2) A többi túlélő kiválasztása diverzitás alapján
		while (survivors.size() < populationSize && !candidates.isEmpty()) {
			
			int bestIndex = 0;
			double bestDistance = -1.0;  // max-min távolság
			
			// Végigmegyünk minden jelölten
			for (int i = 0; i < candidates.size(); i++) {
				RealVectorIndividual cand = candidates.get(i);
				
                // A jelölt távolsága a túlélők közül a legközelebbihez
				double minDistToSurvivors = Double.POSITIVE_INFINITY;
				
				for (RealVectorIndividual surv : survivors) {
					double d = distance(cand, surv);
					if (d < minDistToSurvivors) {
						minDistToSurvivors = d;
					}
				}
				
                // Max-min választás:
                // azt keressük, amelynek legnagyobb a "legközelebbi túlélőtől való távolsága"
				if (minDistToSurvivors > bestDistance) {
					bestDistance = minDistToSurvivors;
					bestIndex = i;
				}
			}
			
            // A legdiverzebb jelölt bekerül a túlélők közé
			survivors.add(candidates.get(bestIndex));
			candidates.remove(bestIndex);
		}
		
		return survivors;
	}
	
	//Euklideszi távolság két valós vektoros egyed között.
	private double distance(RealVectorIndividual a, RealVectorIndividual b) {
		double sum = 0.0;
		for (int i = 0; i < a.genes.length; i++) {
			double diff = a.genes[i] - b.genes[i];
			sum += diff * diff;
		}
		return Math.sqrt(sum);
	}

}
