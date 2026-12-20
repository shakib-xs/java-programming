// Quadratic Equation Program
// Without User Input (Static Values)

public class QEquation {
    public static void main (String[] args) {
        double a = 1;
        double b = -5;
        double c = 6;
        double d = b*b - 4*a*c;
        double x1, x2, x;

        if (d>0) {
            x1 = (-b + Math.sqrt(d)) / (2*a);
            x2 = (-b - Math.sqrt(d)) / (2*a);
            System.out.println("x1 is = " + x1);
            System.out.println("x2 is = " + x2);
        } else if (d==0) {
            x = -b / (2*a);
            System.out.println("x is = " + x);
        } else {
            System.out.println("Roots are imaginary");
        }
    }
}