
class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int digit = ch - '0';

                if (digit > max) {
                    second = max;
                    max = digit;
                } 
                else if (digit < max && digit > second) {
                    second = digit;
                }
            }
        }

        return second;
    }
}
