import java.util.*;

class Duplicates {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                list.add(arr[i]);
            }
        }
        list.add(arr[arr.length-1]);
        return list;
    }

    public static void main(String[] args) {
        Duplicates obj=new Duplicates();
        int[] arr={1,2,3,3};
        int[] arr1={1,2};
        System.out.println(obj.removeDuplicates(arr));
        System.out.println(obj.removeDuplicates(arr1));
    }
}
