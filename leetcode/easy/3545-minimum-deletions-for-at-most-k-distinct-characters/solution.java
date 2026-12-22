import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] arr = new int[26];
        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[count++] = freq[i];
            }
        }

        if (count <= k) {
            return 0;
        }

        Arrays.sort(arr, 0, count);

        int deletions = 0;

        for (int i = 0; i < count - k; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}