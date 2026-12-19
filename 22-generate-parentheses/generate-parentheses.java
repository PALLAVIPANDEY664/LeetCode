class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        backTrack(n, 0, 0, current, result);
        return result;
    }
    
    private void backTrack(int n, int open, int close, StringBuilder current, List<String> result){
        if(current.length() == 2 * n){
            result.add(current.toString());
            return;
        }
        if(open < n){
            current.append('(');
            backTrack(n, open+1, close, current, result);
            current.setLength(current.length() - 1);
        }
        if(close < open){
            current.append(')');
            backTrack(n, open, close+1, current, result);
            current.setLength(current.length() - 1);
        }
    }
}