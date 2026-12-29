import java.util.*;

class PrefixSum {
    public ArrayList<Integer> prefSum(int[] arr) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        int[] sum=new int[arr.length];
        sum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum[i]=sum[i-1]+arr[i];
        }
        for(int j:sum){
            list.add(j);
        }
        return list;
    }

    public static void main(String[] args) {
        int[] arr={10,20,10,5,15};
        PrefixSum obj=new PrefixSum();
        System.out.println(obj.prefSum(arr));
    }
}