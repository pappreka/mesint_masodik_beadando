package GeneticAlgorithms;

import java.util.Random;


public class TwoPointCrossover implements CrossoverOperator {
	
	private final Random rand;

    /**
     * Konstruktor külső random generátorral,
     * amely reprodukálható futásokat tesz lehetővé.
     */
	public TwoPointCrossover(Random rand) {
		this.rand = rand;
	}

	@Override
	public RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2) {
        // Dimenzió (gének száma)
		int dim = p1.genes.length;
		
        // Ha csak egyetlen gén van, akkor nem lehet érdemi crossover → p1 másolata
		if (dim < 2) {
			return p1.copy();
		}
		
        // Két véletlen vágási pont (0..dim-1 tartományban)
		int c1 = rand.nextInt(dim);
		int c2 = rand.nextInt(dim);
		
        // Gondoskodunk róla, hogy c1 < c2 legyen (ha kell, megcseréljük)
		if (c1 > c2) {
			int temp = c1;
			c1 = c2;
			c2 = temp;
		}
		
        // Ha a két pont ugyanaz → valójában nincs crossover
		if (c1 == c2) {
			return p1.copy();
		}
		
        // Gyerek inicializálása p1 génjeinek másolatával
		RealVectorIndividual child = p1.copy();
		
        // A c1–c2 közötti szakasz p2 génjeivel felülírásra kerül
		for (int i = c1; i <= c2; i++) {
			child.genes[i] = p2.genes[i];
		}
		
        // Visszaadjuk az elkészült utódot
		return child;
	}

}
