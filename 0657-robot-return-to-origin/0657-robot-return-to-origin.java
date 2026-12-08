class Solution {
    public boolean judgeCircle(String moves) {
        int up = 0;
        int right =0;

        for(char ch : moves.toCharArray())
        {
            if(ch=='U') up++;
            else if(ch=='R') right++;
            else if(ch=='D') up--;
            else right--;
        }
        if(right==0 && up==0) return true;
        else return false;
    }
}