// Read bits, set count = 0.
// Copy each bit to output.
// If bit is 1 increase count, else count = 0.
// When count = 5 add a 0 and reset count.
// Add flag 01111110 at both ends.

import java.util.*;

class BitStuff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary data: ");
        String s = sc.nextLine(), r = "";
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            r += s.charAt(i);

            if (s.charAt(i) == '1')
                count++;
            else
                count = 0;

            if (count == 5) {
                r += "0";
                count = 0;
            }
        }
        System.out.println("'01111110'" + r + "'01111110'");

    }
}