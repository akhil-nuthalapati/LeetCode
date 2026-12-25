class Solution {
    private void recurPerm(int ind,int[] arr,List<List<Integer>> ans){
        if(ind == arr.length){
            ArrayList<Integer> ds = new ArrayList<Integer>();
            for(int i =0;i<arr.length;i++){
                ds.add(arr[i]);
            }
            ans.add(new ArrayList<Integer> (ds));
            return;
        }
        for(int i = ind;i<arr.length;i++){
            swap(i,ind,arr);
            recurPerm(ind+1,arr,ans);
            swap(i,ind,arr);
        }
    }
    private void swap(int i, int ind, int[] arr){
        int t = arr[i];
        arr[i] = arr[ind];
        arr[ind] = t;
    }

    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        recurPerm(0,arr,ans);
        return ans;
    }
}