class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(i%2==0){
                sb.append(ch);
            }else{
                int num=ch-'0';
                char ch1=(char)(s.charAt(i-1)+num);
                sb.append(ch1);
            }
        }
        return sb.toString();
    }
}