class Solution {
    public int minDeletion(String s, int k) {
        int []arr = new int[26];
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            arr[ch-'a']++;
        }
        Arrays.sort(arr);
        int sum = 0;
        for(int i = 0; i<arr.length - k; i++){
            sum+=arr[i];
        }
        return sum;
    }
}