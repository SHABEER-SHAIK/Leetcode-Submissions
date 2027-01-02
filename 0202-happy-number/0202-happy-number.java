class Solution {
    static int digsquare(int n){
        int digit,sum=0;
        while(n>0){
            digit=n%10;
            sum+=digit*digit;
            n=n/10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        HashMap<Integer,Integer>map=new HashMap<>();
        while(n>=1){
            n=digsquare(n);
            if(n==1){
                return true;
            }
            if(map.containsKey(n)){
                return false;
            }
            map.put(n,0);
        }
        return false ;
    }
}