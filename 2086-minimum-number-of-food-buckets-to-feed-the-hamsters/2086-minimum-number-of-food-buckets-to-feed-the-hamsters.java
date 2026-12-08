class Solution {
    public int minimumBuckets(String hamsters) {
        int cnt = 0;

        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        for (int i = 0; i < n; ++i) {

            if (arr[i] == 'H') {
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    cnt++;
                    i += 2;
                }
                else if (i > 0 && arr[i - 1] == '.') {
                    cnt++;
                }
                else {
                    return -1;
                }
            }

        }

        return cnt;

    }
}