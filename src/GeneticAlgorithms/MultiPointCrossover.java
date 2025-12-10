package GeneticAlgorithms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;


public class MultiPointCrossover implements CrossoverOperator {
	
	private final Random rand;
	private final int points;  // Kívánt vágási pontok száma
	
	//rand   külső véletlenszám-generátor (reprodukálhatóság miatt jó)
	//points vágási pontok száma (K)
	public MultiPointCrossover(Random rand, int points) {
		this.rand = rand;
		this.points = points;
	}

	@Override
	public RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2) {
		
        // Dimenzió (gének száma)
		int dim = p1.genes.length;
		
        // Ha kevesebb mint 2 gén van, nem érdemes crossover-t végezni
		if (dim < 2) {
			return p1.copy();
		}
		
        // Tényleges vágási pontszám:
        // - Legalább 1,
        // - Legfeljebb dim - 1 (nem lehet vágni a teljes hossz után),
        // - Nem több, mint a konstruktorban kért "points".
		int k = Math.min(points, Math.max(1, dim - 1));
		
        // Egyedi vágási pontok gyűjtése halmazban (hogy ne legyen duplikáció)
        // A vágási pontok 1 és dim-1 között vannak (a 0. pozíció előtt és a végén nem vágunk)
		Set<Integer> cutSet = new HashSet<>();
		while (cutSet.size() < k) {
			int pos = 1 + rand.nextInt(dim - 1);
			cutSet.add(pos);
		}
		
        // A halmazból tömböt készítünk, majd rendezzük növekvő sorrendbe
		int[] cuts = cutSet.stream().mapToInt(Integer::intValue).toArray();
		Arrays.sort(cuts);
		
        // Kezdetben a gyerek p1 másolata
		RealVectorIndividual child = p1.copy();
		
        // fromFirst jelzi, hogy az aktuális szegmens p1-ből (true) vagy p2-ből (false) jön
		boolean fromFirst = true;
		
        // cutIndex: éppen melyik vágási pontnál járunk
		int cutIndex = 0;
		
        // Végigmegyünk az összes génpozíción
		for (int i = 0; i < dim; i++) {
            // Ha elértünk egy vágási pontot, szegmenst váltunk (p1 ↔ p2)
			if (cutIndex < cuts.length && i == cuts[cutIndex]) {
				fromFirst = !fromFirst;
				cutIndex++;
			}
			
            // Az aktuális gén vagy p1-ből, vagy p2-ből kerül a gyerekbe
			child.genes[i] = fromFirst ? p1.genes[i] : p2.genes[i];
		}
		
        // Elkészült utód visszaadása
		return child;
	}

}
