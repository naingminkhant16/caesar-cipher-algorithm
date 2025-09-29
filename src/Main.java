public class Main {
    public static void main(String[] args) {
        CaesarCipherService cipherService = new CaesarCipherService();
        String plainText = "NAING MIN KHANT";
        int key = 5;
        System.out.println("Plain Text :" + plainText);
        String cipher = cipherService.encrypt(plainText, key);
        System.out.println("Encrypted Cipher Text : " + cipher);

        String decryptedText = cipherService.decrypt(cipher, key);
        System.out.println("Decrypted Cipher Text : " + decryptedText);
    }
}
