class Solution {
    public int threeSumClosest(int[] arr, int tar) {
        Arrays.sort(arr);
        int closest = arr[0] + arr[1] + arr[2];
        int n = arr.length;
        for(int i = 0;i<n-2;i++){
        int left = i+1;
        int right = n-1;
        while(left < right){
            int sum = arr[i]+arr[left]+arr[right];
            if(Math.abs(sum - tar) < Math.abs(closest - tar)) closest = sum;
            if(sum < tar) left++;
            else if(sum > tar) right--;
            else return tar;
        }
        }
        return closest;
    }
}
