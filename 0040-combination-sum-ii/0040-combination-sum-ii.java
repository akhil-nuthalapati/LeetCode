class Solution {
    private void findcomb(int ind, int[] arr, int tar, List<List<Integer>> ans, ArrayList<Integer> ds) {
        if(ind == arr.length) {
            if(tar == 0)
                ans.add(new ArrayList<>(ds));
            return;
        }
        if(arr[ind] <= tar) {
            ds.add(arr[ind]);
            findcomb(ind + 1, arr, tar - arr[ind], ans, ds);
            ds.remove(ds.size() - 1);
        }
        while(ind + 1 < arr.length && arr[ind] == arr[ind + 1]) ind++;

        findcomb(ind + 1, arr, tar, ans, ds);
    }
    public List<List<Integer>> combinationSum2(int[] arr, int tar) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        findcomb(0, arr, tar, ans, new ArrayList<>());
        return ans;
    }
}