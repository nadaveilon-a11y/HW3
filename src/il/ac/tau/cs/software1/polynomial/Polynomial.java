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
		this.coefficients = new double[1];
	}

	private static double[] TrimZeros(double[] coefficients){
		int end = coefficients.length - 1;
		while (end > 0 && coefficients[end] == 0) end -= 1;
		double[] new_coefficients = new double[end + 1];
		for (int i = 0; i <= end; i++){
			new_coefficients[i] = coefficients[i];
		}
		return new_coefficients;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = TrimZeros(coefficients);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.coefficients.length-1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= this.coefficients.length) return 0;
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < this.coefficients.length-1) this.coefficients[n] = c;
		else{
			double[] new_coefficient = new double[n+1];
			new_coefficient[n] = c;
			for (int i = 0; i < n; i++){
				new_coefficient[i] = getCoefficient(i);
			}
			this.coefficients = TrimZeros(new_coefficient);
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int min_len = Math.min(this.coefficients.length, polynomial.coefficients.length);
		int max_len = Math.max(this.coefficients.length, polynomial.coefficients.length);
		Polynomial max_pol = (max_len == this.coefficients.length) ? this : polynomial;
		double[] new_coefficients = new double[max_len];
		for(int i = 0; i < max_len; i++){
			if (i<min_len) new_coefficients[i] = polynomial.coefficients[i] + this.coefficients[i];
			else new_coefficients[i] = max_pol.coefficients[i];
		}
		return new Polynomial(new_coefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] new_coefficient = new double[this.coefficients.length];
		for (int i = 0; i < this.coefficients.length; i++){
			new_coefficient[i] = this.coefficients[i] * a;
		}
		return new Polynomial(new_coefficient);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0.0;
		for (int i = 0; i < this.coefficients.length; i++){
			sum += this.coefficients[i] * (Math.pow(x, i));
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length == 1) return new Polynomial();
		double[] new_coefficient = new double[this.coefficients.length-1];
		for (int i = 1; i < this.coefficients.length; i++){
			new_coefficient[i-1] = this.coefficients[i] * i;
		}
		return new Polynomial(new_coefficient);
	}
	

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derivative = this.getFirstDerivation();
		Polynomial sec_derivative = derivative.getFirstDerivation();
		return derivative.computePolynomial(x) == 0 && sec_derivative.computePolynomial(x) != 0;
	}
}
