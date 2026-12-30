package problems;

public class Problem67AddBinary {
    public String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1;
        int carry = 0;
        while (i >= 0 && j >= 0) {
            int aChar = a.charAt(i) - '0';
            int bChar = b.charAt(j) - '0';
            int sumChar = (aChar + bChar + carry) % 2;
            carry = (aChar + bChar + carry) / 2;
            result.append(sumChar);
            i--;
            j--;
        }
        while (i >= 0) {
            int aChar = a.charAt(i) - '0';
            int sumChar = (aChar + carry) % 2;
            carry = (aChar + carry) / 2;
            result.append(sumChar);
            i--;
        }
        while (j >= 0) {
            int bChar = b.charAt(j) - '0';
            int sumChar = (bChar + carry) % 2;
            carry = (bChar + carry) / 2;
            result.append(sumChar);
            j--;
        }
        if (carry != 0) {
            result.append(carry);
        }
        return result.reverse().toString();
    }
}
