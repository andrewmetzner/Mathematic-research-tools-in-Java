package p1;

import java.util.*;
import java.util.regex.*;

class Complex {
    double re, im;

    Complex(double re, double im) { this.re = re; this.im = im; }

    Complex add(Complex b) { return new Complex(this.re + b.re, this.im + b.im); }
    Complex mul(Complex b) {
        return new Complex(this.re*b.re - this.im*b.im, this.re*b.im + this.im*b.re);
    }
    double abs() { return Math.hypot(re, im); }

    @Override
    public String toString() {
        return String.format("%.6f %s %.6fi", re, (im>=0?"+":"-"), Math.abs(im));
    }

    static Complex parse(String s) {
        s = s.replaceAll("\\s+", "");
        if (s.endsWith("i")) {
            String noI = s.substring(0,s.length()-1);
            if (noI.equals("") || noI.equals("+")) return new Complex(0,1);
            if (noI.equals("-")) return new Complex(0,-1);
            // general a+bi
            Pattern p = Pattern.compile("([-+]?\\d*\\.?\\d*)([-+]\\d*\\.?\\d*)");
            Matcher m = p.matcher(noI);
            if(m.matches()) return new Complex(Double.parseDouble(m.group(1)), Double.parseDouble(m.group(2)));
            return new Complex(0, Double.parseDouble(noI));
        }
        // purely real
        return new Complex(Double.parseDouble(s),0);
    }
}

public class Demo {
    public static void main(String[] args) {
        double escapeRadius = 1e6;
        int maxIter = 50;

        // Generate z0 list from 1+3i down to 1+1.6i in steps of -0.1
        List<Complex> z0List = new ArrayList<>();
        for(double im=3.0; im>=1.6-1e-9; im-=0.1){
            z0List.add(new Complex(1.0, im));
        }

        // Iterate orbits
        for(int orbitIdx=0; orbitIdx<z0List.size(); orbitIdx++){
            Complex z0 = z0List.get(orbitIdx);
            Complex z = new Complex(z0.re, z0.im);
            List<Complex> orbit = new ArrayList<>();
            orbit.add(new Complex(z.re, z.im));
            boolean escaped = false;
            int escapeIndex = -1;

            for(int i=1;i<=maxIter;i++){
                Complex next = z.mul(z).add(z); // z^2 + z
                orbit.add(next);
                z = next;
                if(!Double.isFinite(next.re) || !Double.isFinite(next.im) || next.abs()>escapeRadius){
                    escaped=true;
                    escapeIndex = orbit.size()-1;
                    break;
                }
            }

            System.out.println("Orbit "+orbitIdx+" (z0 = "+z0+"): ");
            for(int i=0;i<orbit.size();i++){
                System.out.println(" z["+i+"] = "+orbit.get(i));
            }
            if(escaped) System.out.println(" ** Escape detected at z["+escapeIndex+"] **");
            System.out.println();
        }
    }
}
