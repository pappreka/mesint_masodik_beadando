package GeneticAlgorithms;

import java.util.List;
import java.util.Random;


//<T> olyan egyedtípus, amely megvalósítja a HasFitness interfészt
public class RouletteSelection<T extends HasFitness> implements SelectionStrategy<T> {
	
	private final Random rand;

	//rand véletlenszám-generátor reprodukálható futásokhoz
	public RouletteSelection(Random rand) {
		this.rand = rand;
	}

	@Override
	public T select(List<T> population) {
		
		// Összes fitness kiszámítása
		double sum = 0.0;
		for (T ind : population) {
			sum += ind.getFitness();
		}
		
		// Rulettkerék pörgetése: véletlen érték 0..sum között
		double r = rand.nextDouble() * sum;
		
		double cum = 0.0;

		// Végigmegyünk a populáción, és megkeressük azt az egyedet,
		// ahol a kumulatív összeg először átlépi az r értéket.
		for (T ind : population) {
			cum += ind.getFitness();
			if (cum >= r) {
				return ind;
			}
		}
		
		// Biztonsági visszatérés: ha valamiért nem találtuk meg, akkor az utolsó egyedet adjuk vissza
		return population.get(population.size() - 1);
	}

}
