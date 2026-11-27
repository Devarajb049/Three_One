
import java.util.*;

class GoBackN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();

        System.out.print("Enter window size: ");
        int w = sc.nextInt();

        System.out.print("Enter lost frame number: ");
        int lost = sc.nextInt();

        for (int i = 1; i <= n; i += w) {
            for (int j = i; j < i + w && j <= n; j++) {
                System.out.println("Sending Frame " + j);
            }

            if (lost >= i && lost < i + w && lost <= n) {
                for (int j = lost; j <= n; j++) {
                    System.out.println("Resending Frame " + j);
                }
                break;
            }
        }

        System.out.println("Transmission Completed");
    }
}
