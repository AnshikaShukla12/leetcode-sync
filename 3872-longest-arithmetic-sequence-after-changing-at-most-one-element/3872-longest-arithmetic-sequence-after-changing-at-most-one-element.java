class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[] l=new int[n];
        int[] r=new int[n];
        Arrays.fill(l,1);
        Arrays.fill(r,1);
        for(int i=1;i<n;i++){
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                l[i]=l[i-1]+1;
            } 
            else {
                l[i] = 2;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(i<=n-3 && nums[i+1]-nums[i]==nums[i+2]-nums[i+1]){
                r[i]=r[i+1]+1;
            }
            else{
                r[i]=2;
            }
        }
        int best=0;
        for(int x:l)best=Math.max(best,x);
        for(int i=0;i<n;i++){
            if(i>=1) best=Math.max(best, l[i-1]+1);
            if(i<=n-2)best=Math.max(best,r[i+1]+1);
            if(i>=1 && i<=n-2 && (nums[i+1]-nums[i-1])%2==0){
                int d = (nums[i+1] - nums[i-1]) / 2;
                int left = (i >= 2 && nums[i-1] - nums[i-2] == d) ? l[i-1] : 1;
                int right = (i <= n - 3 && nums[i+2] - nums[i+1] == d) ? r[i+1] : 1;
                best = Math.max(best, left + 1 + right);
            }
        }
        return best;
    }
}