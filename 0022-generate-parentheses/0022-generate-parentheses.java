class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generate(ans, "", n, n);
        return ans;
    }

    void generate(List<String> ans, String combination, int open, int close) {
        if (open > close) return;
        if (open == 0 && close == 0) {
            ans.add(combination);
            return;
        }
        if (open > 0) generate(ans, combination + "(", open - 1, close);
        if (close > 0) generate(ans, combination + ")", open, close - 1);
    }
}