class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        if(n == 1){
            return 0;
        }



        long []pref = new long[n];
        int []suff = new int[n];

        pref[0] = nums[0];
        suff[n-1] = nums[n-1];


        for(int i = 1; i < n; i++){
            pref[i] = nums[i]+pref[i-1];
        }

        // for(int i = n-2; i >= 0; i--){
        //     suff[i] = suff[i+1]+nums[i];
        // }

        int index = 0;
        long avg = Math.abs(pref[0] - (pref[n-1]-pref[0])/(n-1));

        for(int i = 1; i < n; i++){
            long pre = pref[i]/(i+1);
            long suf = 0;

            if(i != n-1)
               suf = (pref[n-1]-pref[i])/(n-i-1);
            long currAvg = Math.abs(pre - suf);

            if(avg > currAvg){
                avg = currAvg;
                index = i;
            }
        }
        return index;
    }
}