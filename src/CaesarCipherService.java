import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Caesar Cipher Formula |
 * Encrypt Formula -> C = (P + k) mod 26 |
 * Decrypt Formula -> P = (C - k) mod 26 |
 * C = Cipher text |
 * P = Plain Text |
 * k = The shift value or key (a number from 1 to 25)
 */
public class CaesarCipherService {
    private final List<Character> alphabets = new ArrayList<>();

    public CaesarCipherService() {
        for (int i = 0; i < 26; i++) {
            char character = (char) ('A' + i);
            this.alphabets.add(character);
        }
    }

    public String encrypt(String plainText, int key) {
        char[] chars = plainText.toUpperCase().toCharArray();
        List<Character> cipherList = new ArrayList<>();

        for (char i : chars) {
            if (i == ' ') {
                cipherList.add(' ');
                continue;
            }
            int p = this.alphabets.indexOf(i);
            int C = (p + key) % 26;
            cipherList.add(alphabets.get(C));
        }
        return cipherList.stream().map(String::valueOf).collect(Collectors.joining());
    }

    public String decrypt(String cipherText, int key) {
        char[] chars = cipherText.toUpperCase().toCharArray();
        List<Character> plainList = new ArrayList<>();

        for (char i : chars) {
            if (i == ' ') {
                plainList.add(' ');
                continue;
            }
            int C = this.alphabets.indexOf(i);
            int p = (C - key) % 26;
            if (p < 0) p = 26 + p;
            plainList.add(alphabets.get(p));
        }
        return plainList.stream().map(String::valueOf).collect(Collectors.joining());
    }
}
