class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        SubSets(0,arr,new ArrayList<Integer>(),ans);
        return ans;
    }
    private void SubSets(int ind,int []arr,List<Integer> ds,List<List<Integer>> ans){
        if(ind == arr.length){
            ans.add(new ArrayList<Integer>(ds));
            return;
        }
        ds.add(arr[ind]);
        SubSets(ind+1,arr,ds,ans);
        ds.remove(ds.size()-1);
        SubSets(ind+1,arr,ds,ans);
    }
}