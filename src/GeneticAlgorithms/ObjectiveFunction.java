package GeneticAlgorithms;

public interface ObjectiveFunction {
	
	// A függvény dimenziója
	int getDimension();
	// A keresési tartomány alsó határai dimenziónként
	double[] getLowerBounds();
	// A keresési tartomány felső határai dimenziónként
	double[] getUpperBounds();
	// Kiértékeli a függvényt a megadott bemeneti vektorra
	double evaluate(double[] x);

}
