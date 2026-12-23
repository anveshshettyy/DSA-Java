class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        Arrays.fill(freq, 999999);

        for(char c : s.toCharArray()) {
            if(freq[c - 'a'] == 999999) freq[c - 'a'] = 0;
            if(freq[c - 'a'] != 999999) freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for(int i = 0; i < 26; i++) {
            if(freq[i] != 999999) distinct++;
        }

        int sum = 0;
        for(int i = 0; i < distinct - k; i++) {
            sum += freq[i];
        }

        return sum;
    }
}