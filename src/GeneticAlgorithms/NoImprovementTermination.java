package GeneticAlgorithms;

import java.util.List;


//<T> a populáció egyedtípusa (HasFitness-t kell implementálnia)
public class NoImprovementTermination<T extends HasFitness> implements TerminationCondition<T> {
	
	private final int patience;   // hány generáción át engedjük a javulás hiányát
	private final double epsilon; // minimális javulási küszöb (pl. floating-point hibák miatt)
	
	private double bestSoFar = Double.POSITIVE_INFINITY; // eddigi legjobb objective
	private int noImprovementCount = 0;                  // hány generáción át nincs javulás

	//patience hány generációig várunk, mielőtt leállítjuk a futást
	//epsilon  minimális javulás, amelyet valódi előrelépésnek tekintünk
	public NoImprovementTermination(int patience, double epsilon) {
		this.patience = patience;
		this.epsilon = epsilon;
	}

	@Override
	public boolean shouldStop(int generation, List<T> population, double bestObjective) {
		
		// Ha a mostani legjobb objektív érték legalább epsilon-nál jobb,
		// mint a korábbi bestSoFar → valódi javulás történt.
		if (bestObjective + epsilon < bestSoFar) {
			bestSoFar = bestObjective;   // új legjobb érték eltárolása
			noImprovementCount = 0;      // stagnációs számláló nullázása
		}
		else {
			// Nem történt javulás → nő a stagnálás számlálója
			noImprovementCount++;
		}

		// Leállás, ha túl hosszú ideig nem volt javulás
		return noImprovementCount >= patience;
	}

}
