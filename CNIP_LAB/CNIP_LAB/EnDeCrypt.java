public class EnDeCrypt {
    public static void main(String[] args) {
        String data = "HELLO";
        int key = 3;
        String enc = "";
        System.out.print("Encrypted Text : ");

        for (int i = 0; i < data.length(); i++) {
            char c = ((char) (data.charAt(i) + key));
            enc += c;

            System.out.print(c);
        }

        System.out.println();

        System.out.print("Decrypted Text : ");

        for (int i = 0; i < enc.length(); i++) {
            char c = ((char) (enc.charAt(i) - key));

            System.out.print(c);

        }
    }
}