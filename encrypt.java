import java.util.*;

public class encrypt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        StringBuilder output = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                char newChar = (char) ('a' + (ch - 'a' + 1) % 26);
                output.append(newChar);
            } else if (ch >= 'A' && ch <= 'Z') {
                char newChar = (char) ('A' + (ch - 'A' + 1) % 26);
                output.append(newChar);
            } else {
                output.append(ch);
            }
        }

        System.out.println(output.toString());
    }
}
