class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        SubSets(0,arr,new ArrayList<Integer>(),ans,true);
        return ans;
    }
    private void SubSets(int ind,int []arr,List<Integer> ds,List<List<Integer>> ans,boolean isPicked){
        if(ind == arr.length){
            ans.add(new ArrayList<Integer>(ds));
            return;
        }
        if(ind == 0 || arr[ind] != arr[ind-1] || isPicked == true){
        ds.add(arr[ind]);
        SubSets(ind+1,arr,ds,ans,true);
        ds.remove(ds.size()-1);
        }
        SubSets(ind+1,arr,ds,ans,false);
    }
}