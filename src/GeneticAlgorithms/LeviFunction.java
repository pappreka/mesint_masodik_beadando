package GeneticAlgorithms;



public class LeviFunction implements ObjectiveFunction {
	
    // A keresési tér alsó és felső határai
	private final double[] lower = {-10.0, -10.0};
	private final double[] upper = {10.0, 10.0};

	@Override
	public int getDimension() {
        // A Levi függvény kétváltozós
		return 2;
	}

	@Override
	public double[] getLowerBounds() {
        // Alsó intervallum visszaadása
		return lower;
	}

	@Override
	public double[] getUpperBounds() {
        // Felső intervallum visszaadása
		return upper;
	}

	@Override
	public double evaluate(double[] x) {
        // Bemeneti változók külön változókba szedése
		double xx = x[0];
		double yy = x[1];
		
        // A függvény első tagja:
        // sin^2(3πx)
		double term1 = Math.sin(3.0 * Math.PI * xx);
		term1 = term1 * term1;
		
        // A második tag:
        // (x - 1)^2 * [1 + sin^2(3πy)]
		double term2 = (xx - 1.0);
		term2 = term2 * term2 * (1.0 + Math.pow(Math.sin(3.0 * Math.PI * yy), 2.0));
		
        // A harmadik tag:
        // (y - 1)^2 * [1 + sin^2(2πy)]
		double term3 = (yy - 1.0);
		double sinTerm3 = Math.sin(2.0 * Math.PI * yy);
		term3 = term3 * term3 * (1.0 + sinTerm3 * sinTerm3);
		
        // A függvény teljes értéke
		return term1 + term2 + term3;
	}
}
