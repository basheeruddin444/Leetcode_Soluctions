class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        StringBuilder str = new StringBuilder();
        for(char ch : s.toCharArray())
        {
            if(ch>=97 && ch<=122 ||(ch>=48 && ch<=57))
            {
                 str.append(ch);
            }
        }

        int i=0;
        int j=str.length()-1;
        while(i<=j){
            if(str.charAt(i)!=str.charAt(j)) return false;
                i++;
                j--;
            

        }
        return true;
    }
}