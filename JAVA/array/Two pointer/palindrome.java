
public class palindrome {

    public static boolean checkPalindrome(String charLine) {
        String lowercaseString = charLine.toLowerCase();
        int i = 0;
        int j = lowercaseString.length() - 1;

        while (i < j) {
            // System.out.println(lowercaseString.charAt(i) + "!=" + lowercaseString.charAt(j));

            if (!Character.isLetterOrDigit(lowercaseString.charAt(i))) {
                i++;
            } else if (!Character.isLetterOrDigit(lowercaseString.charAt(j))) {
                j--;
            } else if (lowercaseString.charAt(i) != lowercaseString.charAt(j)) {

                return false;
            } else {
                i++;
                j--;
            }

        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(checkPalindrome("race a car"));
    }
}
