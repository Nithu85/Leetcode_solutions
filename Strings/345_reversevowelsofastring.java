/*Given a string s, reverse only all the vowels in the string and return it.
The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.
Example 1:
Input: s = "IceCreAm"
Output: "AceCreIm"
Explanation:
The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes "AceCreIm".
Example 2:
Input: s = "leetcode"
Output: "leotcede" */

class Solution {
    public String reverseVowels(String s) {
        String vowels = "aeiouAEIOU";
        ArrayList<Character> list = new ArrayList<>();
        for (char ch : s.toCharArray()) {
            if (vowels.indexOf(ch) != -1) {
                list.add(ch);
            }
        }
        Collections.reverse(list);
        StringBuilder ans = new StringBuilder();
        int j = 0;
        for (char ch : s.toCharArray()) {
            if (vowels.indexOf(ch) != -1) {
                ans.append(list.get(j++));
            } else {
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}