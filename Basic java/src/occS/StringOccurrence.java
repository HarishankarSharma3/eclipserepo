package occS;

public class StringOccurrence {
    public static int countOccurrences(String text, String word) {
        String[] parts = text.split(word);
        return parts.length - 1;
    }

    public static void main(String[] args) {
        String text = "hello world, hello everyone!";
        String word = "o";
        System.out.println("Occurrences: " + 
        countOccurrences(text, word));
    }
}

