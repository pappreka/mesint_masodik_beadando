package GeneticAlgorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


//<T> olyan típus, amely fitness értékkel rendelkezik (HasFitness)
public class RankSurvival<T extends HasFitness> implements SurvivalStrategy<T> {
	
	private final Random rand;
	
	//rand véletlenszám-generátor (reprodukálható futásokhoz ideális)
	public RankSurvival(Random rand) {
		this.rand = rand;
	}

	@Override
	public List<T> selectSurvivors(List<T> currentPop, List<T> offspring, int populationSize) {
		
        // Szülők és utódok összevonása
		List<T> candidates = new ArrayList<>();
		candidates.addAll(currentPop);
		candidates.addAll(offspring);
		
        // Sorbarendezés fitness alapján (csökkenő sorrend)
        // A legjobb egyed kerül index 0-ra → rang = m
		candidates.sort((a, b) -> Double.compare(b.getFitness(), a.getFitness()));
		
        // Túlélők listája
		List<T> survivors = new ArrayList<>();
		
        // Addig választunk, amíg meg nem telik a populáció
		while (survivors.size() < populationSize && !candidates.isEmpty()) {
			
			int m = candidates.size();  // jelenlegi jelöltek száma
			
            // A rangok összege: m + (m-1) + ... + 1 = m(m+1)/2
			double sumRanks = m * (m + 1) / 2.0;
			
            // Rulettkerék rang alapján
			double r = rand.nextDouble() * sumRanks;
			double cum = 0.0;
			
            // Biztonsági alapérték: ha valamiért nem találunk megfelelő egyedet,
            // akkor legyen az utolsó a kiválasztott
			int idxChosen = m - 1;
			
            // Rang-alapú rulettkerék keresése
			for (int i = 0; i < m; i++) {
				cum += (m - i);  // aktuális rang hozzáadása
				if (cum >= r) {
					idxChosen = i;
					break;
				}
			}
			
            // Kiválasztott túlélő hozzáadása
			survivors.add(candidates.get(idxChosen));
			
            // Az egyed eltávolítása a jelöltek közül, hogy ne legyen újraválasztás
			candidates.remove(idxChosen);
		}
		
        // Túlélők visszaadása
		return survivors;
	}

}
