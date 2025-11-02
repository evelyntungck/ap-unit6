public class ppap
{
public static void main (String [] args) {
        String msg = "I have a pen, I have an pineapple";
        System.out.println (ppap(msg));
        String pp = "tacocat";
        System.out.println (isPalindrome (pp));
        int binary = 23;
        System.out.println (convertToBinary (binary));
        String r = "Did u see her?";
        System.out.println (pigLatin(r));
}

public static String ppap(String str) {
    int comma = str.indexOf(",");

    String pen = str.substring(0, comma);
    String pineapple = str.substring(comma + 1);

    String word1 = pen.substring(pen.lastIndexOf(" ") + 1);
    String word2 = pineapple.substring(pineapple.lastIndexOf(" ") + 1);

    return "Uh! " + word2 + " " + word1 + "!";
}
    
public static boolean isPalindrome(String str) {
    String nonLetters = ",.:;()[]{}!@#$%^&* -_+=?/\\\"'";

    String space = "";
    str = str.toLowerCase();

    for (int i = 0; i < str.length(); i++) {
        String ch = str.substring(i, i + 1);
        if (!nonLetters.contains(ch)) {
            space += ch;
        }
    }

    int left = 0;
    int right = space.length() - 1;

    while (left < right) {
        if (space.charAt(left) != space.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }

    return true;
}

public static String convertToBinary (int num) {
    String result = "";
    
    while (num > 0) {
        int remainder = num%2;
        result = remainder + result;
        num = num/2;
    } return result;
}
    
    public static String pigLatin(String msg) {
    String result = "";
    String word = "";

    for (int i = 0; i < msg.length(); i++) {
        char ch = msg.charAt(i);

        if (ch != ' ') {
            word += ch;
        } else {
            if (word.length() > 2) {
                result += word.substring(1) + word.charAt(0) + "ay";
            } else {
                result += word;
            }
            result += " ";
            word = "";
        }
    }

    if (!word.equals("")) {
        if (word.length() > 2) {
            result += word.substring(1) + word.charAt(0) + "ay";
        } else {
            result += word;
        }
    }

    return result;
}
}