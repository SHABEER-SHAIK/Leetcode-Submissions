class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0,j=k;
        int n=arr.length;
        for(int i=0;i<k;i++){
            sum=sum+arr[i];
        }
        int avg=sum/k;
        int count=0;
        if(avg>=threshold){
            count++;
        }
        int i=0;
        while(i<n-k && j<n){
            
            sum=sum+arr[j]-arr[i];
            i++;j++;
            avg=sum/k;
            if(avg>=threshold){
                count++;
            }
        }
        return count;
    }
}