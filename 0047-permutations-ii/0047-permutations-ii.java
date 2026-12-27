class Solution {
    public List<List<Integer>> permuteUnique(int[] arr) {
        Arrays.sort(arr);
        boolean[] visited = new boolean[arr.length];
        List<List<Integer>> ans = new ArrayList<>();
        solve(arr,ans,new ArrayList<Integer>(),visited);
        return ans;
    }
    private void solve(int[] arr,List<List<Integer>> ans,ArrayList<Integer> ds,boolean[] visited){
        if(arr.length == ds.size()){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i =0;i<arr.length;i++){
            if(visited[i]) continue;
            if(i!=0 && arr[i] == arr[i-1] && !visited[i-1]) continue;
            ds.add(arr[i]);
            visited[i] = true;
            solve(arr,ans,ds,visited);
            ds.remove(ds.size()-1);
            visited[i] = false;
        }
    }
}