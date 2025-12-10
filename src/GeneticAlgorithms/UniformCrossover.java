package GeneticAlgorithms;

import java.util.Random;


public class UniformCrossover implements CrossoverOperator {
	
	private final Random rand;

    //rand külső random generátor a reprodukálhatóság érdekében
	public UniformCrossover(Random rand) {
		this.rand = rand;
	}

	@Override
	public RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2) {
        
        // A génvektor mérete
		int dim = p1.genes.length;
		
        // A gyerek kezdetben p1 másolata
		RealVectorIndividual child = p1.copy();
		
        // Minden génpozíciónál eldöntjük, melyik szülőtől jön az érték
		for (int i = 0; i < dim; i++) {
            // rand.nextBoolean() → 50% esély
			if (rand.nextBoolean()) {
				child.genes[i] = p2.genes[i];   // gén p2-ből
			}
            // ha false, akkor marad a p1ből származó gén
		}
		
        // Létrehozott utód visszaadása
		return child;
	}

}
