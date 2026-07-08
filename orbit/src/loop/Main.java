package loop;

import java.util.*;

class Complex {
    double re, im;
    Complex(double re, double im) { this.re = re; this.im = im; }
    @Override
    public String toString() {
        return String.format("%.1f %s %.1fi", re, (im >= 0 ? "+" : "-"), Math.abs(im));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter start imaginary part: ");
        double startIm = scanner.nextDouble();
        System.out.print("Enter end imaginary part: ");
        double endIm = scanner.nextDouble();
        double step = 0.1;
        double realPart = 1.0;

        List<Complex> list = new ArrayList<>();
        for (double im = startIm; im >= endIm - 1e-9; im -= step) {
            list.add(new Complex(realPart, im));
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) System.out.print(",");
        }
        System.out.println();
    }
}
