class Solution {
    public int subarraySum(int[] nums, int k) {
       int count=0;
       int sum=0;
           Map<Integer, Integer> map = new HashMap<>();
map.put(0,1);
for(int x:nums)
{
    sum+=x;
    count+=map.getOrDefault(sum-k,0);
    map.merge(sum,1,Integer::sum);
}
       return count;
    }
}