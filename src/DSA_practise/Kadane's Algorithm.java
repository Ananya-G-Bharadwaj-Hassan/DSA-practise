class Kadane {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int maxsum=sum;
        for(int i=k;i<=arr.length-1;i++){
            sum+=arr[i]-arr[i-k];
            maxsum=Math.max(maxsum,sum);
        }
        return maxsum;
    }

    public static void main(String[] args) {
        int[] arr={100,200,300,400};
        Kadane obj=new Kadane();
        System.out.println(obj.maxSubarraySum(arr,2));
    }

}