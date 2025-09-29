import java.io.File;
import java.io.FileNotFoundException;

public class Driver {
    public static void main(String [] args) throws FileNotFoundException  {
        Polynomial p = new Polynomial();
        // System.out.println(p.evaluate(3));
        double[] c1 = {-14.5,-12.07,1,1.7,52.54};
        int[] e1 = {2,1,4,3,0};
        Polynomial p1 = new Polynomial(c1,e1);
        double[] c2 = {2,4.4,-12.1,-11.7,-17.6,48.4,14.8};
        int[] e2 = {6,5,4,3,2,1,0};
        Polynomial p2 = new Polynomial(c2,e2);
        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        if(s.hasRoot(-3.7))
            System.out.println("k is a root of s");
        else
            System.out.println("k is not a root of s");
        Polynomial r = p1.multiply(p2);
        System.out.println("r(2) = " + r.evaluate(2));
        if(r.hasRoot(2))
            System.out.println("k is a root of r");
        else
            System.out.println("k is not a root of r");
        File f = new File("C:\\Users\\Aaron\\Downloads\\testPoly.txt");
        Polynomial pFile = new Polynomial(f);
        System.out.println("pFile(0.1) = " + pFile.evaluate(0.1));
        String sFile = "C:\\Users\\Aaron\\Downloads\\newTest.txt";
        p1.saveToFile(sFile);
    }
}

// 5x^2 - 2 - 3x^3 + x^5
// -3 + 2.1x - 1.5x^3