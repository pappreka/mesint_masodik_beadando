package GeneticAlgorithms;



public class BoothFunction implements ObjectiveFunction {
	
    // A keresési tér alsó határai (x és y esetén)
	private final double[] lower = {-10.0, -10.0};

    // A keresési tér felső határai
	private final double[] upper = {10.0, 10.0};
	
	@Override
	public int getDimension() {
        // A Booth függvény kétváltozós
		return 2;
	}

	@Override
	public double[] getLowerBounds() {
        // Az alsó intervallumot
		return lower;
	}

	@Override
	public double[] getUpperBounds() {
        // A felső intervallumot
		return upper;
	}

	@Override
	public double evaluate(double[] x) {
        // Booth függvény definíciója:
        // f(x, y) = (x + 2y - 7)^2 + (2x + y - 5)^2

        // Első lineáris komponens
		double a = x[0] + 2.0 * x[1] - 7.0;

        // Második lineáris komponens
		double b = 2.0 * x[0] + x[1] - 5.0;

        // A két komponens négyzetösszege adja a függvény értékét
		return a * a + b * b;
	}
}
