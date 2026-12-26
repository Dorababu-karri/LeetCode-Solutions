class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int b[]=new int[101];
        for(int i:bulbs){
            b[i]=(b[i]==0)?1:0;
        }
        bulbs.clear();
        for(int i=1;i<=100;i++) if(b[i]==1) bulbs.add(i);
        return bulbs;
    }
}