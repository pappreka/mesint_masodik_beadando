package GeneticAlgorithms;

public interface CrossoverOperator {
	
	//Két szülő (p1 és p2) keresztezése.
	RealVectorIndividual crossover(RealVectorIndividual p1, RealVectorIndividual p2);

}
