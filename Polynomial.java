import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Polynomial{
    double[] coefficients;
    int[] exponents;

    public Polynomial() {
        coefficients = new double[0];
        exponents = new int[0];
    }

    public Polynomial(double[] coefficients, int[] exponents) {
        this.coefficients = new double[coefficients.length];
        this.exponents = new int[exponents.length];
        for (int i=0;i<coefficients.length;i++) {
            this.coefficients[i] = coefficients[i];
            this.exponents[i] = exponents[i];
        }
    }

    public Polynomial(File file) throws FileNotFoundException {
        Scanner input = new Scanner(file);
        String line = input.nextLine();
        double[] arrayCoefficients = new double[line.length()];
        int[] arrayExponents = new int[line.length()];
        String[] splitPlus = line.split("\\+");
        int index = 0;
        for (String s : splitPlus) {
            String[] splitMinus = s.split("\\-");
            boolean plus = true;
            for (String t : splitMinus) {
                if (t.isEmpty()) continue;
                double tempCoefficient=1;
                int tempExponent=0;
                String[] splitX = t.split("x");
                if (!splitX[0].isEmpty()) tempCoefficient = -1 * Double.parseDouble(splitX[0]);
                if (plus) {
                    tempCoefficient *= -1;
                    plus = false;
                }
                if (splitX.length==2) {
                    if (!splitX[1].isEmpty()) tempExponent = Integer.parseInt(splitX[1]);
                    else tempExponent = 1;
                }
                arrayCoefficients[index] = tempCoefficient;
                arrayExponents[index] = tempExponent;
                index++;
            }
        }
        coefficients = new double[index];
        exponents = new int[index];
        for (int i=0;i<index;i++) {
            coefficients[i] = arrayCoefficients[i];
            exponents[i] = arrayExponents[i];
        }
        input.close();
    }

    public Polynomial createNonZero() {
        int count = 0;
        for (int i=0;i<coefficients.length;i++) {
            if (coefficients[i]!=0) count++;
        }
        double[] newCoefficients = new double[count];
        int[] newExponents = new int[count];
        int k=0;
        for (int i=0;i<coefficients.length;i++) {
            if (coefficients[i]!=0) {
                newCoefficients[k]=coefficients[i];
                newExponents[k]=exponents[i];
                k++;
            }
        }
        return new Polynomial(newCoefficients,newExponents);
    }

    public int maxExponent() {
        int k=0;
        for (int i=0;i<exponents.length;i++) {
            k = Math.max(k,exponents[i]);
        }
        return k;
    }

    public Polynomial add(Polynomial p) {
        double[] newCoefficients = new double[Math.max(this.maxExponent(),p.maxExponent())+1];
        int[] newExponents = new int[Math.max(this.maxExponent(),p.maxExponent())+1];
        for (int i=0;i<newExponents.length;i++) {
            newCoefficients[i] = 0;
            newExponents[i] = i;
        }
        for (int i=0;i<coefficients.length;i++) {
            newCoefficients[exponents[i]] += coefficients[i];
        }
        for (int i=0;i<p.coefficients.length;i++) {
            newCoefficients[p.exponents[i]] += p.coefficients[i];
        }
        Polynomial poly = new Polynomial(newCoefficients, newExponents);
        return poly.createNonZero();
    }

    public double evaluate(double x) {
        double result=0;
        for (int i=0;i<coefficients.length;i++) {
            result += coefficients[i] * Math.pow(x,exponents[i]);
        }
        return result;
    }
    
    public boolean hasRoot(double x) {
        if (this.evaluate(x)==0) {
            return true;
        }
        else return false;
    }

    public Polynomial multiply(Polynomial p) {
        double[] newCoefficients = new double[this.maxExponent() + p.maxExponent()+1];
        int[] newExponents = new int[this.maxExponent() + p.maxExponent()+1];
        for (int i=0;i<newExponents.length;i++) {
            newCoefficients[i] = 0;
            newExponents[i] = i;
        }
        for (int i=0;i<coefficients.length;i++) {
            for (int j=0;j<p.coefficients.length;j++) {
                newCoefficients[exponents[i]+p.exponents[j]] += coefficients[i] * p.coefficients[j];
            }
        }
        Polynomial poly = new Polynomial(newCoefficients, newExponents);
        return poly.createNonZero();
    }

    public void saveToFile(String fileName) {
        try {
            FileWriter output = new FileWriter(fileName, false);
            String s = "";
            for (int i=0;i<coefficients.length;i++) {
                if ((coefficients[i]>1 && i==0) || coefficients[i]<-1) s = s + Double.toString(coefficients[i]);
                if (coefficients[i]>1 && i>0) s = s + "+" + Double.toString(coefficients[i]);
                if (coefficients[i]==-1) s = s + "-";
                if (coefficients[i]==1) s = s + "+";
                if (exponents[i]==1) s = s + "x";
                if (exponents[i]>1) s = s + "x" + Integer.toString(exponents[i]);
            }
            output.write(s.toString());
            output.close();
        } catch (IOException e) {
            System.err.println("Error");
        }
    }
}