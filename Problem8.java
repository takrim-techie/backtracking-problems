class Problem8 {
    public static String keypad[] = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

    public static void findCombination(String str, int idx, StringBuilder ans) {
        // base case
        if (idx == str.length()) {
            System.out.println(ans);
            return;
        }

        // current digit
        int digit = str.charAt(idx) - '0';
        String mapping = keypad[digit];

        // recursion
        for (int i = 0; i < mapping.length(); i++) {
            char curr = mapping.charAt(i);

            ans.append(curr);
            findCombination(str, idx + 1, ans);
            ans.deleteCharAt(ans.length() - 1);
        }
    }

    public static void main(String args[]) {
        findCombination("23", 0, new StringBuilder());
    }
}
