class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        int expectedSum=n*(n+1)/2;
        int[] result= new int[2];
        int sum=0;
        HashSet<Integer> set= new HashSet<>();
        for(int x:nums){
            if(!set.add(x)){
                result[0]=x;

            }
            sum=sum+x;

        }
        
            int diff=expectedSum-(sum-result[0]);
            result[1]=diff;
        
        return result;
    }
}