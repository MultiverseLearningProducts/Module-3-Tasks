import java.util.*;

public class InitialCode {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a, b = 0, c = 0;
        System.out.println("How many?");
        a = s.nextInt();
        s.nextLine();
        String[] f = new String[a * 2];
        double[] d = new double[a * 2];
        int i = 0;
        while (i < a) {
            System.out.println("Name?");
            f[i] = s.nextLine();
            i++;
        }
        i = 0;
        while (i < a) {
            System.out.println("Pay?");
            try {
                d[i] = s.nextDouble();
            } catch (Exception e) {
                d[i] = 0;
                s.next();
            }
            b++;
            i++;
        }
        for (int j = 0; j < a; j++) {
            c += d[j];
        }
        double e = 0;
        if (a > 0) {
            e = (double)c / a;
        }
        System.out.println("Total: " + c);
        for (int k = 0; k < a; k++) {
            System.out.println(f[k] + " paid " + d[k] + ", should pay " + e);
        }
        s.close();
    }
}
