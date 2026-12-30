class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        double sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        double maxAvg = Integer.MIN_VALUE;
        double current_avg=sum/k;
        if(current_avg>maxAvg){
            maxAvg=current_avg;
        }
        int i=0,j=k;
        while(i<n-k  && j<n){
           
            sum=sum-nums[i]+nums[j];
            current_avg=sum/k;
            i++;
            j++;
            if(current_avg>maxAvg){
                maxAvg=current_avg;
            }

        }
        return maxAvg;

    }
}