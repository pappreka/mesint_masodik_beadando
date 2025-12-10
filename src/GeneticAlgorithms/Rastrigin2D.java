package GeneticAlgorithms;



public class Rastrigin2D implements ObjectiveFunction {
	
    // A Rastrigin függvény konstans paramétere
	private static final double A = 10.0;

    // A keresési tér alsó határai mindkét dimenzióra (x és y)
	private final double[] lower = {-5.12, -5.12};

    // A keresési tér felső határai mindkét dimenzióra (x és y)
	private final double[] upper = {5.12, 5.12};
 
	@Override
	public int getDimension() {
        // A függvény kétváltozós (x és y)
		return 2;
	}

	@Override
	public double[] getLowerBounds() {
        // A tartomány alsó széle
		return lower;
	}

	@Override
	public double[] getUpperBounds() {
        // A tartomány felső széle
		return upper;
	}

	@Override
	public double evaluate(double[] x) {
        // A Rastrigin függvény 2D változata:
        // f(x, y) = 20 + (x^2 - 10 cos(2πx)) + (y^2 - 10 cos(2πy))

        // x komponens része
		double fx = x[0] * x[0] - A * Math.cos(2.0 * Math.PI * x[0]);

        // y komponens része
		double fy = x[1] * x[1] - A * Math.cos(2.0 * Math.PI * x[1]);

        // A teljes érték visszaadása
		return 2.0 * A + fx + fy;
	}
}
