
/**
 * Simple n-dimensional mathematical Vector implementation (uses double components).
 * Immutable-style methods return new Vector instances; helper mutating methods are provided too.
 */
import java.util.Arrays;
import java.util.Objects;

public final class Vector {
    private final double[] comps;

    // ---------- Constructors ----------
    public Vector(int dimension) {
        if (dimension <= 0)
            throw new IllegalArgumentException("Dimension must be > 0");
        this.comps = new double[dimension];
    }

    public Vector(double... components) {
        if (components == null || components.length == 0)
            throw new IllegalArgumentException("Provide at least one component");
        this.comps = Arrays.copyOf(components, components.length);
    }

    public Vector(Vector other) {
        this(other.comps);
    }

    // ---------- Basic access ----------
    public int dimension() {
        return comps.length;
    }

    public double get(int i) {
        checkIndex(i);
        return comps[i];
    }

    public Vector with(int i, double value) {
        checkIndex(i);
        double[] c = Arrays.copyOf(comps, comps.length);
        c[i] = value;
        return new Vector(c);
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= comps.length)
            throw new IndexOutOfBoundsException("Index " + i + " out of bounds for length " + comps.length);
    }

    // ---------- Arithmetic (immutable, returns new Vector) ----------
    public Vector add(Vector other) {
        ensureSameDim(other);
        double[] r = new double[comps.length];
        for (int i = 0; i < r.length; i++)
            r[i] = comps[i] + other.comps[i];
        return new Vector(r);
    }

    public Vector subtract(Vector other) {
        ensureSameDim(other);
        double[] r = new double[comps.length];
        for (int i = 0; i < r.length; i++)
            r[i] = comps[i] - other.comps[i];
        return new Vector(r);
    }

    public Vector scale(double scalar) {
        double[] r = new double[comps.length];
        for (int i = 0; i < r.length; i++)
            r[i] = comps[i] * scalar;
        return new Vector(r);
    }

    public double dot(Vector other) {
        ensureSameDim(other);
        double sum = 0.0;
        for (int i = 0; i < comps.length; i++)
            sum += comps[i] * other.comps[i];
        return sum;
    }

    public double magnitude() {
        double sum = 0.0;
        for (double v : comps)
            sum += v * v;
        return Math.sqrt(sum);
    }

    public Vector normalize() {
        double mag = magnitude();
        if (mag == 0.0)
            throw new ArithmeticException("Cannot normalize zero vector");
        return scale(1.0 / mag);
    }

    public double distanceTo(Vector other) {
        return this.subtract(other).magnitude();
    }

    /** Projection of this vector onto 'other' (returns projection vector) */
    public Vector projectOnto(Vector other) {
        double denom = other.dot(other);
        if (denom == 0.0)
            throw new ArithmeticException("Cannot project onto zero vector");
        double scalar = this.dot(other) / denom;
        return other.scale(scalar);
    }

    // ---------- Mutating helpers (optional) ----------
    /**
     * Returns a new Vector equal to this but with elements modified by the provided
     * delta array (same dim).
     */
    public Vector addInPlaceDelta(double... delta) {
        if (delta.length != comps.length)
            throw new IllegalArgumentException("Delta must match dimension");
        double[] r = Arrays.copyOf(comps, comps.length);
        for (int i = 0; i < r.length; i++)
            r[i] += delta[i];
        return new Vector(r);
    }

    // ---------- Utilities ----------
    private void ensureSameDim(Vector other) {
        if (other == null)
            throw new NullPointerException("Other vector is null");
        if (other.dimension() != this.dimension())
            throw new IllegalArgumentException(
                    "Vectors must have same dimension: " + this.dimension() + " vs " + other.dimension());
    }

    @Override
    public String toString() {
        return "Vector" + Arrays.toString(comps);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Vector))
            return false;
        Vector v = (Vector) o;
        return Arrays.equals(this.comps, v.comps);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(comps));
    }

    // ---------- Example main/demo ----------
    public static void main(String[] args) {
        Vector a = new Vector(1.0, 2.0, 3.0);
        Vector b = new Vector(4.0, -1.0, 2.0);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("a + b = " + a.add(b));
        System.out.println("a - b = " + a.subtract(b));
        System.out.println("2 * a = " + a.scale(2.0));
        System.out.println("a · b = " + a.dot(b));
        System.out.printf("||a|| = %.4f%n", a.magnitude());
        System.out.println("Normalized a = " + a.normalize());
        System.out.printf("Distance a->b = %.4f%n", a.distanceTo(b));
        System.out.println("Projection of a onto b = " + a.projectOnto(b));
    }
}
