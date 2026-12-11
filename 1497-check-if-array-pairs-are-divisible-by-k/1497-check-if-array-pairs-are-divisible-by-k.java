class Solution {
    public boolean canArrange(int[] arr, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:arr){
            map.put((((x%k)+k)%k),map.getOrDefault((((x%k)+k)%k),0)+1);
        }
        if(map.getOrDefault(0,0)%2!=0) return false;
        for(int i=1;i<=k/2;i++){
            int ch=k-i;
            int count1 = map.getOrDefault(i, 0);
            int count2 = map.getOrDefault(ch, 0);
            if (count1 != count2) return false;
        }
        return true;
    }
}