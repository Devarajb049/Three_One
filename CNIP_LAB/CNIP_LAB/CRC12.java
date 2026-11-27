
import java.util.*;

class CRC12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String data = sc.next();
        String gen = "1100000001111";

        data += "000000000000";
        char[] a = data.toCharArray();

        for (int i = 0; i < data.length() - 12; i++) {
            if (a[i] == '1') {
                for (int j = 0; j < 13; j++) {
                    a[i + j] = (a[i + j] == gen.charAt(j)) ? '0' : '1';
                }
            }
        }

        String crc = new String(a).substring(data.length() - 12);
        System.out.println("CRC-12: " + crc);
        System.out.println("Final Data: " + data.substring(0, data.length() - 12) + crc);
    }
}
