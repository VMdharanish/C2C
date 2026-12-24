class no_length_function{
    public void no_function(int nums[]){
        int c=0;
        for(int i:nums){
            c++;
        }
        System.out.println(c);
    }
    public static void main(String[] arg){
        length_ obj = new length_();
        int arr[] = {1,4,8,5,7,5,6,1,4,7,6,1};
        obj.no_function(arr);
    }
}
