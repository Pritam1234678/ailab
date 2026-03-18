public class HillClimbing {

    static double objective(double x) {
        return -x * x + 5;
    }

    static double[] generateNeighbors(double x, double stepSize) {
        return new double[]{x + stepSize, x - stepSize};
    }

    static double[] hillClimbing(double initial, int nIterations, double stepSize) {

        double current = initial;
        double currentEval = objective(current);

        for (int i = 0; i < nIterations; i++) {

            double[] neighbors = generateNeighbors(current, stepSize);

            double eval1 = objective(neighbors[0]);
            double eval2 = objective(neighbors[1]);

            double bestNeighbor;
            double bestEval;

            if (eval1 > eval2) {
                bestNeighbor = neighbors[0];
                bestEval = eval1;
            } else {
                bestNeighbor = neighbors[1];
                bestEval = eval2;
            }

            if (bestEval > currentEval) {
                current = bestNeighbor;
                currentEval = bestEval;

                System.out.printf("Step %d: x = %.4f, f(x) = %.4f\n",
                        i + 1, current, currentEval);
            } else {
                System.out.println("No better neighbors found. Algorithm converged.");
                break;
            }
        }

        return new double[]{current, currentEval};
    }

    public static void main(String[] args) {

        double initialGuess = 2.0;

        double[] result = hillClimbing(initialGuess, 100, 0.1);

        System.out.printf("\nBest solution x = %.4f, f(x) = %.4f",
                result[0], result[1]);
    }
}