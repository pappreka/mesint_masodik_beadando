package GeneticAlgorithms;



public class TspInstance {

	//Távolságmátrix
	//distances[i][j] a város i → j távolságát adja
    private final double[][] distances;

    //distances N×N távolságmátrix. distances[i][j] >= 0, és általában szimmetrikus, de az algoritmus nem feltételezi a szimmetriát.
    public TspInstance(double[][] distances) {
        this.distances = distances;
    }

    //a városok (csomópontok) száma
    public int getCityCount() {
        return distances.length;
    }

    //Két város távolságát adja vissza.
    public double distance(int a, int b) {
        return distances[a][b];
    }

    //Egy teljes TSP útvonal hosszát számítja ki.
    public double tourLength(int[] s) {
        double dist = 0.0;

        int prev = s[0];
        // Végigmegyünk a sorrend elemein, és összeadjuk a távolságokat
        for (int i = 1; i < s.length; i++) {
            int current = s[i];
            dist += distance(prev, current);
            prev = current;
        }

        // Visszatérés a kiindulási városba
        dist += distance(s[s.length - 1], s[0]);

        return dist;
    }

}
