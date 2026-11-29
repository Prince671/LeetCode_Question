class Solution {
    public static int reverse(int x){
        int reverse=0;
        while(x>0){
            int digit=x%10;
            reverse=reverse*10+digit;
            x/=10;
        }
        return reverse;
    }
    public boolean sumOfNumberAndReverse(int num) {
        if(num==0){
            return true;
        }
        for(int i=1; i<num; i++){
            if(i+reverse(i)==num){
                return true;
            }
        }
        return false;
    }
}