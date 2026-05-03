import java.util.Scanner;

public class AnagramChecker {

    public static void sortCharacters(char[] characters) {
        for (int i = 0; i < characters.length - 1; i++) {
            for (int j = 0; j < characters.length - i - 1; j++) {
                if (characters[j] > characters[j + 1]) {
                    char temp = characters[j];
                    characters[j] = characters[j + 1];
                    characters[j + 1] = temp;
                }
            }
        }
    }

    public static boolean areAnagrams(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstChars = firstWord.toCharArray();
        char[] secondChars = secondWord.toCharArray();

        sortCharacters(firstChars);
        sortCharacters(secondChars);

        for (int i = 0; i < firstChars.length; i++) {
            if (firstChars[i] != secondChars[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        String firstWord = inputReader.nextLine();
        String secondWord = inputReader.nextLine();

        if (areAnagrams(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}