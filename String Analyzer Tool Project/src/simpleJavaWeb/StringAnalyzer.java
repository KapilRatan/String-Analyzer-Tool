
package simpleJavaWeb;

public class StringAnalyzer {

    private String originalString;

    public void setOriginalString(String str) {
        this.originalString = str;
    }

    public String getOriginalString() {
        return originalString;
    }

    public int calculateLength() {
        return originalString.length();
    }

    public String convertToUpperCase() {
        return originalString.toUpperCase();
    }

    public String convertToLowerCase() {
        return originalString.toLowerCase();
    }

    public boolean isPalindrome() {
        String clean = originalString.replaceAll("\\s+", "").toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    public int countWords() {
        if (originalString.trim().isEmpty()) return 0;
        return originalString.trim().split("\\s+").length;
    }

    public char extractCharacter(int index) {
        return originalString.charAt(index);
    }

    public String trimString() {
        return originalString.trim();
    }
}

