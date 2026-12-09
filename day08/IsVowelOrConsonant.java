//Write a program to check whether a character is a vowel or consonant.
class IsVowelOrConsonant {
    public static void main(String[] args) {
        char ch = '8';

        // Convert to lowercase to simplify the check
        char lowerCh = Character.toLowerCase(ch);

        if (lowerCh >= 'a' && lowerCh <= 'z') {
            if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u') {
                System.out.println(ch + " is a vowel.");
            } else {
                System.out.println(ch + " is a consonant.");
            }
        } else {
            System.out.println(ch + " is not an alphabet letter.");
        }
    }
}
	 