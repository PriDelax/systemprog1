import java.util.Scanner;
public class Main {
    public static int resByDivision(double a, double b){
        double c = a / (1 / b);
        return (int) (c);
    }
    public static double recurse(double a, double b) {
        if (a == 0 || b == 0) return 0;
        if (b > 0) return (int) (a + recurse(a, b - 1));
        else return (int) -recurse(a, -b);
    }
    public static void cycles(double a, double b){
        int result = 0;
        for (double i = 0;i < b; i++){
            result += a;
        }
        System.out.println(result);
    }
    public static int logarithm(double a, double b){
        if (a == 0 || b == 0){
            return 0;
        }
        double res = Math.exp(Math.log(a)+Math.log(b));
        return (int) res;
    }
    public static int Bit(double a, double b){
        int result = 0;
        int z = (int) a;
        int v = (int) b;
        while (v > 0){
            if ((v & 1) == 1){
                result += z;
            }
            z <<= 1;
            v >>= 1;
        }
        return (int) result;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextInt();
        double b= scanner.nextInt();
        System.out.println(resByDivision(a,b));
        cycles(a,b);
        System.out.println(recurse(a,b));
        System.out.println(logarithm(a,b));
        System.out.println(Bit(a,b));
    }
}
