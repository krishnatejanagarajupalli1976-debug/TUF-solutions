class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> res=new ArrayList<>();
        HashMap<Integer,Integer> freq=new HashMap<>();

        for(int x:nums)
        {
            freq.put(x,freq.getOrDefault(x,0)+1);
        }
        for(int x:freq.keySet())
        {
            if(freq.get(x)>n/3)
            {
                res.add(x);
            }
        }
        return res;
        
    }
}