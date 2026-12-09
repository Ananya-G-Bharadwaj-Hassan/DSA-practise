class Palindrome {
    public boolean isPalinSent(String s) {
        // code here
        //Convert Uppercase-->>LowerCase and Remove space also.
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        //Apply two Pointer approach.
        int start=0;
        int end=s.length()-1;
        while(start<=end){
            //Conditions for Paliondrome:
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            //Upadte both pointers:
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        Palindrome obj=new Palindrome();
        System.out.println(obj.isPalinSent("Mam"));
    }
}