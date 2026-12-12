import java.util.Scanner;
import java.util.stream.IntStream;

public class Turret {
    public static void main (String[] args) {


        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for(int i = 0; i < T; i++) {

            Integer x1 = sc.nextInt();
            Integer y1 = sc.nextInt();
            Integer r1 = sc.nextInt();
            Integer x2 = sc.nextInt();
            Integer y2 = sc.nextInt();
            Integer r2 = sc.nextInt();

            double d = Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
            double D = d*d;
            Integer LMinus = (r1 - r2) * (r1 - r2);
            Integer LPlus = (r1 + r2) * (r1 + r2);

//            if (IntStream.of(x1,x2,y1,y2).allMatch(n -> Math.abs(n) <= 10000)
//                    && IntStream.of(r1,r2).allMatch(n -> 1 <= n && n <= 10000)) {
//            }


            if ( d == 0 && r1.equals(r2) ) {
                System.out.println(-1);
            } else if ( LMinus < D && D < LPlus ) {
                System.out.println(2);
            } else if ( D == LPlus || D == LMinus) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        }
    }
}