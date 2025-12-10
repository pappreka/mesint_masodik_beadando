package GeneticAlgorithms;

import java.util.Random;


public class RealVectorIndividual implements HasFitness {

    //Az egyed génjei (valós számok)
    double[] genes;

    //Fitness érték – ezt a szelekciós operátorok használják
    double fitness;

    //A kiértékelt objektív függvény értéke az adott génvektorra
    double objectiveValue;

    //Létrehoz egy új egyedet adott dimenzióval
    //dim a génvektor dimenziója
    public RealVectorIndividual(int dim) {
        this.genes = new double[dim];
    }

    //Véletlen egyed generálása az objektív függvény megadott tartományán belül
    public static RealVectorIndividual randomIndividual(ObjectiveFunction f, Random rand) {
        int d = f.getDimension();
        RealVectorIndividual ind = new RealVectorIndividual(d);
        double[] lb = f.getLowerBounds();
        double[] ub = f.getUpperBounds();

        // Minden gén véletlenszerű a [lowerBound, upperBound] tartományban
        for (int i = 0; i < d; i++) {
            ind.genes[i] = lb[i] + (ub[i] - lb[i]) * rand.nextDouble();
        }
        return ind;
    }

    //Mély másolat készítése az egyedről (gének + fitness + objective)
    public RealVectorIndividual copy() {
        RealVectorIndividual c = new RealVectorIndividual(genes.length);
        System.arraycopy(this.genes, 0, c.genes, 0, genes.length);
        c.fitness = this.fitness;
        c.objectiveValue = this.objectiveValue;
        return c;
    }

    //Kiértékeli az egyed objektív függvényét
    public double objective(ObjectiveFunction f) {
        return f.evaluate(genes);
    }

    //Fitness érték lekérdezése (HasFitness interfész)
    @Override
    public double getFitness() {
        return fitness;
    }

}
