class Solution {
    public int[] constructRectangle(int area) {
        int a[] = new int[2];
        int b = (int)Math.sqrt(area);
        while(b>0){
            if(b*(area/b)==area){
                a[0]=(int)area/(int)b;
                a[1]=(int)b;
                return a;
            }
            b--;
        }return a;
    }
}