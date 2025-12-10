package GeneticAlgorithms;

import java.util.Random;


public class PathRelinkingCrossover implements CrossoverOperator {
	
	private final Random rand;
	
	
	//Konstruktor külső random generátorral.
	public PathRelinkingCrossover(Random rand) {
		this.rand = rand;
	}

	@Override
	public RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2) {
		
        // Dimenzió meghatározása
		int dim = p1.genes.length;
		
        // Gyerek p1 másolataként indul
		RealVectorIndividual child = p1.copy();
		
        // Minden génhez külön véletlen súly generálása
		for (int i = 0; i < dim; i++) {
			
            // a ∈ [0, 1], folyamatos eloszlás
			double a = rand.nextDouble();
			
            // p1 → p2 irányú lépés interpolációval
            // Ha a = 0 → child[i] = p1[i]
            // Ha a = 1 → child[i] = p2[i]
            // Közte bármi → egyenesen interpolált érték
			child.genes[i] = p1.genes[i] + a * (p2.genes[i] - p1.genes[i]);
		}
		
		return child;
	}

}
