class Solution {
    public int[] dailyTemperatures(int[] temperature) {
        int n=temperature.length;
        int ans[]=new int[n];
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperature[i] > temperature[stack.peek()]){
                int previousindex=stack.pop();
                ans[previousindex]=i-previousindex;

            }
            stack.push(i);
        }
        return ans;
    }
}