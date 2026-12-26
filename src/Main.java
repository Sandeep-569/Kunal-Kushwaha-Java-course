import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        //subarray code
        int[] nums = {1, 2, 3};

        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, 0, new ArrayList<>(), ans);
        System.out.println(ans);

    }
    static void solve(int[] nums, int i, List<Integer> temp, List<List<Integer>> ans){
        if(i == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        solve(nums,i+1,temp,ans);
        temp.remove(temp.size()-1);
        solve(nums,i+1,temp,ans);
    }
}