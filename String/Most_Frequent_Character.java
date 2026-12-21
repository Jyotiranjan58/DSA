/*
Most Frequent Character (geeksforgeeks)

Given a string s of lowercase English letters, find the character that occurs the most. If more than one character has the maximum frequency, return the lexicographically smallest one.

Examples:

Input: s = "testsample"
Output: 'e'
Explanation: 'e' is the character which is having the highest frequency.

*/

public class Most_Frequent_Character {
    static char maxOccurringChar(String s) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char currChar = s.charAt(i);
            freq[currChar - 'a']++;

        }
        int maxFreq = -1;
        char ans = 'a';

        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                ans = (char) (i + 'a');
            }
        }
        return ans;
    }
}
