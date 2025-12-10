package GeneticAlgorithms;



public interface TspCrossover {
	
	//Két TSP szülő keresztezése.
	TspIndividual crossover(TspIndividual p1, TspIndividual p2);

}
