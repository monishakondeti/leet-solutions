
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store frequencies of characters that exist
        ArrayList<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Already at most k distinct characters
        if (list.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;

        // Remove the least frequent characters
        int removeCount = list.size() - k;

        for (int i = 0; i < removeCount; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
