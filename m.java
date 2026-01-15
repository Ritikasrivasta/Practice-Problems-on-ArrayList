import java.util.ArrayList;
import java.util.Scanner;

public class QueryLines {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        ArrayList<ArrayList<Integer>> data = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            int count = sc.nextInt(); 
            ArrayList<Integer> line = new ArrayList<>();

            for (int j = 0; j < count; j++) {
                line.add(sc.nextInt());
            }
            data.add(line);
        }

        int Q = sc.nextInt();

        for (int i = 0; i < Q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();

            try {
               
                System.out.println(data.get(x - 1).get(y - 1));
            } catch (Exception e) {
                System.out.println("ERROR!");
            }
        }
    }
}
