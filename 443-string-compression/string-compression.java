class Solution {
    public int compress(char[] chars) {
       int n=chars.length;
       StringBuilder str=new StringBuilder();
       for(int i=0;i<n;i++){
        int count=1;
        while(i+1<n&&chars[i]==chars[i+1]){
            count++;
            i++;
        }
        str.append(chars[i]);
        if(count>1){
            str.append(count);
        }
       }
       for(int i=0;i<str.length();i++){
        chars[i]=str.charAt(i);
       }
       
       return str.length();
    }
}