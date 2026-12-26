import java.util.*;

class SubarraySum {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        // code here
        int left=0;
        long sum=0;

        for(int right=0;right<arr.length;right++){
            sum+=arr[right];

            while(left<=right && sum>target){
                sum-=arr[left++];
            }
            if(sum==target && left<=right){
                return new ArrayList<>(Arrays.asList(left+1, right+1));
            }
        }
        return new ArrayList<>(Arrays.asList(-1));
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,7,5};
        SubarraySum obj=new SubarraySum();
        System.out.println(obj.subarraySum(arr, 12));
    }
}
