package GeneticAlgorithms;

import java.util.Random;

public class OnePointCrossover implements CrossoverOperator {
	
	private final Random rand;
	
    /**
     * Konstruktor, mely külső random generátort fogad.
     * Ez lehetővé teszi a reprodukálható futásokat.
     */
	public OnePointCrossover(Random rand) {
		this.rand = rand;
	}

	@Override
	public RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2) {
        // Dimenzió (gének száma)
		int dim = p1.genes.length;
		
        // Ha csak 1 gén van, nincs értelme crossover-nek → visszatérünk egy p1 másolattal
		if (dim < 2) {
			return p1.copy();
		}
		
        // Vágási pont kiválasztása [1, dim-1] között
        // Példa: dim=5 → cut lehet 1,2,3 vagy 4
		int cut = 1 + rand.nextInt(dim - 1);
		
        // Új gyerek létrehozása p1 másolataként
		RealVectorIndividual child = p1.copy();
		
        // A cut ponttól a végéig p2 génjeit vesszük át
		for (int i = cut; i < dim; i++) {
			child.genes[i] = p2.genes[i];
		}
		
        // Létrehozott utód visszaadása
		return child;
	}

}
