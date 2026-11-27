public class DistVector {
    public static void main(String[] args) {
        int cost[][] = {
                { 0, 2, 7 },
                { 2, 0, 1 },
                { 7, 1, 0 }
        };
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    if (cost[i][k] + cost[k][j] < cost[i][j]) {
                        cost[i][j] = cost[i][k] + cost[k][j];
                    }
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(cost[i][j] + " ");
            }
            System.out.println();

        }
    }
}