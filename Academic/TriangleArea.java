// Triangle Area Program
// Without User Input (Static Values)

public class TriangleArea {
    public static void main(String[] args) {
        double a = 10;
        double b = 20;
        double c = 25;
        double s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Triangle Area is = " + area);
    }
}