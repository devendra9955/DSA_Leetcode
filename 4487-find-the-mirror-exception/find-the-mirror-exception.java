class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        int flag = -1;

        for(int i = 0; i < n; i++) {
            int reversed = 0;
            int temp = nums[i];

            while(temp > 0) {
                int rem = temp % 10;
                reversed = reversed * 10 + rem;
                temp = temp / 10;
            }

            boolean found = false;

            for(int j = 0; j < n; j++) {
                if(i != j && reversed == nums[j]) {
                    found = true;
                    break;
                }
            }

            if(!found && reversed != nums[i]) {
                flag = nums[i];
                break;
            }
        }

        return flag;
    }
}