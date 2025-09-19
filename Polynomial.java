public class Polynomial {
    private double[] coefficients;

    public Polynomial() {
        coefficients = new double[0];
    }

    public Polynomial(double[] arr) {
        coefficients = new double[arr.length];
        for (int i=0;i<arr.length;i++) {
            coefficients[i]=arr[i];
        }
    }

    public Polynomial add(Polynomial p) {
        double[] d_new;
        if (coefficients.length>p.coefficients.length) d_new = coefficients;
        else d_new = p.coefficients;
        for (int i=0;i<Math.min(coefficients.length,p.coefficients.length);i++) {
            d_new[i]=coefficients[i]+p.coefficients[i];
        }
        return new Polynomial(d_new);
    }

    public double evaluate(double x) {
        double value = 0;
        for (int i=0;i<coefficients.length;i++) {
            value = value + coefficients[i] * Math.pow(x,i);
        }
        return value;
    }

    public boolean hasRoot(double x) {
        double value = evaluate(x);
        if (value==0) return true;
        else return false;
    }
}