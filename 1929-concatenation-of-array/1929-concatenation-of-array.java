import java.util.*;

class Solution {
    public int[] getConcatenation(int[] nums) {

        ArrayList<Integer> resultList = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            resultList.add(nums[i]);
        }

        for (int i = 0; i < nums.length; i++) {
            resultList.add(nums[i]);
        }

        int[] result = new int[resultList.size()];

        for (int i = 0; i < resultList.size(); i++) {
            result[i] = resultList.get(i);
        }

        return result;
    }
}