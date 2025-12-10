package GeneticAlgorithms;

import java.util.List;
import java.util.Random;

//<T> olyan egyedtípus, amely megvalósítja a HasFitness interfészt
public class TournamentSelection<T extends HasFitness> implements SelectionStrategy<T> {
	
	private final int k;       // a torna mérete (hány egyed vesz részt)
	private final Random rand; // véletlenszám-generátor

	//rand véletlenszám-generátor reprodukálhatósághoz
	//k   torna mérete (minél nagyobb, annál erősebb a szelekciós nyomás)
	public TournamentSelection(Random rand, int k) {
		this.rand = rand;
		this.k = k;
	}

	@Override
	public T select(List<T> population) {
		
		// Véletlen első jelölt
		T best = population.get(rand.nextInt(population.size()));
		
		// A többi k-1 jelöltet kiválasztjuk, és megkeressük köztük a legjobbat
		for (int i = 1; i < k; i++) {
			T challenger = population.get(rand.nextInt(population.size()));
			
			// A nagyobb fitnessű egyed marad a "best"
			if (challenger.getFitness() > best.getFitness()) {
				best = challenger;
			}
		}
		
		return best; // torna győztese
	}

}
