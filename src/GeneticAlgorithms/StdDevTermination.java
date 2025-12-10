package GeneticAlgorithms;

import java.util.List;



public class StdDevTermination implements TerminationCondition<RealVectorIndividual> {
	
	private final double threshold; // szórásküszöb

	//threshold ha a szórás ennél kisebb, akkor a GA leáll
	public StdDevTermination(double threshold) {
		this.threshold = threshold;
	}

	@Override
	public boolean shouldStop(int generation,
	                          List<RealVectorIndividual> population,
	                          double bestObjective) {
		
		// Üres populáció esetén nem állítjuk le a GA-t
		if (population.isEmpty()) {
			return false;
		}
		
		// Dimenzió (génszám)
		int dim = population.get(0).genes.length;
		
		// A populáció átlaga dimenziónként
		double[] mean = new double[dim];
		
		// Átlag kiszámítása
		for (RealVectorIndividual ind : population) {
			for (int i = 0; i < dim; i++) {
				mean[i] += ind.genes[i];
			}
		}
		for (int i = 0; i < dim; i++) {
			mean[i] /= population.size();
		}
		
		// Variancia kiszámítása: minden gén eltérésének négyzete
		double varSum = 0.0;
		for (RealVectorIndividual ind : population) {
			for (int i = 0; i < dim; i++) {
				double diff = ind.genes[i] - mean[i];
				varSum += diff * diff;
			}
		}
		
		// Összesített variancia (átlagolva az összes génre)
		double variance = varSum / (population.size() * dim);
		
		// Szórás (standard deviation)
		double stdDev = Math.sqrt(variance);
		
		// Termináció, ha a szórás kisebb mint a küszöb
		return stdDev < threshold;
	}

}
