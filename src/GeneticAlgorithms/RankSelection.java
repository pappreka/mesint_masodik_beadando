package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


//<T> olyan egyedtípus, amely megvalósítja a HasFitness interfészt
public class RankSelection<T extends HasFitness> implements SelectionStrategy<T> {
	
	private final Random rand;

	//rand véletlenszám-generátor reprodukálható futásokhoz
	public RankSelection(Random rand) {
		this.rand = rand;
	}

	@Override
	public T select(List<T> population) {
		
		// Populáció másolata és rendezése fitness alapján (csökkenő)
		List<T> sorted = new ArrayList<>(population);
		sorted.sort((a, b) -> Double.compare(b.getFitness(), a.getFitness()));
		
		int n = sorted.size();

		// A rangok összege: n + (n-1) + ... + 1 = n(n+1)/2
		double sumRanks = n * (n + 1) / 2.0;

		// Rulettkerék: véletlen szám 0–sumRanks között
		double r = rand.nextDouble() * sumRanks;

		double cum = 0.0;

		// Rank-alapú rulettkerék: keressük azt az indexet, ahol a kumulatív rang átlépi r-t
		for (int i = 0; i < n; i++) {
			cum += (n - i);  // rang = n-i
			if (cum >= r) {
				return sorted.get(i); // kiválasztott egyed
			}
		}

		// Biztonsági visszatérés: az utolsó legyen a kiválasztott
		return sorted.get(n - 1);
	}

}
