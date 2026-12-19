class Solution {
    public String removeDuplicates(String str) {
        int n = str.length();
        Stack<Character> ans = new Stack<>();
        StringBuilder res = new StringBuilder();;
        for(int i = 0;i<n;i++){
            if(ans.isEmpty()){
                ans.push(str.charAt(i));
                continue;
            }
            if(ans.peek() == str.charAt(i)){
                ans.pop();
                continue;
            }
            ans.push(str.charAt(i));
        }
        while(!ans.isEmpty()){
            res.append(ans.peek());
            ans.pop();
        }
        return res.reverse().toString();
    }
}