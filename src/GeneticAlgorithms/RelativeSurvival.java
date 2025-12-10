package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


//<T> egyed típusa, amely rendelkezik fitness értékkel (HasFitness)
public class RelativeSurvival<T extends HasFitness> implements SurvivalStrategy<T> {
	
	private final Random rand;

	//rand külső random generátor a reprodukálhatóság érdekében
	public RelativeSurvival(Random rand) {
		this.rand = rand;
	}

	@Override
	public List<T> selectSurvivors(List<T> currentPop, List<T> offspring, int populationSize) {
		
        // Jelöltek összevonása
		List<T> candidates = new ArrayList<>();
		candidates.addAll(currentPop);
		candidates.addAll(offspring);
		
        // Túlélők listája
		List<T> survivors = new ArrayList<>();
		
        // Addig választunk túlélőket, amíg el nem érjük a populációméretet
        // vagy el nem fogynak a jelöltek
		for (int s = 0; s < populationSize && !candidates.isEmpty(); s++) {
			
            // Összes fitness érték (rulettkerék teljes hossza)
			double sum = 0.0;
			for (T ind : candidates) {
				sum += ind.getFitness();
			}
			
            // Rulettkerék pörgetése: 0 és sum közötti véletlen szám
			double r = rand.nextDouble() * sum;
			
            // kumulatív összeg a megfelelő egyed kiválasztásához
			double cum = 0.0;
			
            // Ha valamiért nem törik meg a ciklus, utolsó egyedet választjuk
			int idxChosen = candidates.size() - 1;
			
            // Kiválasztás a rulettkerék szerint
			for (int i = 0; i < candidates.size(); i++) {
				cum += candidates.get(i).getFitness();
				if (cum >= r) {
					idxChosen = i;
					break;
				}
			}
			
            // A kiválasztott egyed a túlélők közé kerül
			survivors.add(candidates.get(idxChosen));
			
            // És eltávolítjuk a jelöltek közül, hogy ne válasszuk újra
			candidates.remove(idxChosen);
		}
		
        // Túlélők visszaadása
		return survivors;
	}

}
