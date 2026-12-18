package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int degree = coefficients.length - 1; degree > 0; degree--) {
			if (coefficients[degree] != 0.0) {
				return degree;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		return n < coefficients.length ? coefficients[n] : 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			double[] expandedCoefficients = new double[n + 1];
			System.arraycopy(coefficients, 0, expandedCoefficients, 0, coefficients.length);
			coefficients = expandedCoefficients;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int resultDegree = Math.max(getDegree(), polynomial.getDegree());
		double[] resultCoefficients = new double[resultDegree + 1];
		for (int n = 0; n <= resultDegree; n++) {
			resultCoefficients[n] = getCoefficient(n) + polynomial.getCoefficient(n);
		}
		return new Polynomial(resultCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		int degree = getDegree();
		double[] resultCoefficients = new double[degree + 1];
		for (int n = 0; n <= degree; n++) {
			resultCoefficients[n] = coefficients[n] * a;
		}
		return new Polynomial(resultCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int n = getDegree(); n >= 0; n--) {
			result = result * x + coefficients[n]; // more optimal than result += coefficients[n] * Math.pow(x, n)
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = getDegree();
		if (degree == 0) {
			return new Polynomial();
		}

		double[] derivativeCoefficients = new double[degree];
		for (int n = 1; n <= degree; n++) {
			derivativeCoefficients[n - 1] = n * coefficients[n];
		}
		return new Polynomial(derivativeCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivation = getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		return firstDerivation.computePolynomial(x) == 0.0
				&& secondDerivation.computePolynomial(x) != 0.0;
	}
}
