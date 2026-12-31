class Solution {
    static boolean isvowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'|| ch=='u' ){
            return true;
        }
        return false;
            
    }
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(isvowel(ch)){
                count++;
            }
        }
        int maxcount=0,j=k;
        if(count>maxcount){
            maxcount=count;
        }
        int i=0;
        while(i<s.length()-k && j<s.length()){
            if(isvowel(s.charAt(j))){
                count++;
            }
            if(isvowel(s.charAt(i))){
                count--;
            }
            if(count>maxcount){
                maxcount=count;
            }
            i++;j++;
            
        }
        return maxcount;
    }
}