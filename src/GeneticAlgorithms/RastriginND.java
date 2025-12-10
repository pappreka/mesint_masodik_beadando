package GeneticAlgorithms;


public class RastriginND implements ObjectiveFunction {
	
	private static final double A = 10.0; // Rastrigin konstans paramétere
	
	private final int dimension;    // dimenziók száma
	private final double[] lower;   // alsó határok
	private final double[] upper;   // felső határok
	
	//dimension a Rastrigin függvény dimenziója
	public RastriginND(int dimension) {
		this.dimension = dimension;
		this.lower = new double[dimension];
		this.upper = new double[dimension];
		
		// Minden dimenzióra azonos tartomány
		for (int i = 0; i < dimension; i++) {
			lower[i] = -5.12;
			upper[i] = 5.12;
		}
	}

	@Override
	public int getDimension() {
		return dimension;
	}

	@Override
	public double[] getLowerBounds() {
		return lower;
	}

	@Override
	public double[] getUpperBounds() {
		return upper;
	}

	//A Rastrigin függvény kiértékelése a bemeneti vektorra.
	@Override
	public double evaluate(double[] x) {
		double sum = 0.0;
		
		// Σ (x[i]^2 − A cos(2πx[i]))
		for (int i = 0; i < dimension; i++) {
			sum += x[i] * x[i] - A * Math.cos(2.0 * Math.PI * x[i]);
		}
		
		// A*N + összegzett tagok
		return A * dimension + sum;
	}

}
