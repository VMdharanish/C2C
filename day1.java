class day1{
    //print all the intgers elements in an array
    public void array(int nums[]){
        for(int i:nums){
            System.out.println(i);
        }
    }

    //sum of all integers elements in an array
    public void sum(int nums[]){
        int sum = 0;
        for(int i: nums){
            sum+=i;
        }
        System.out.println(sum);
    }

    //odd numbers in an array
    public void odd(int arr[]){
        int c=0;
        for(int i:arr){
            if(i%2 != 0){
                c++;
            }
        }
        System.out.println("Odd number count:"+c);
    }
    public static void main(String[] arg){
        day1 obj = new day1();
        int arr[] = {1,4,8,5,7,5,6,1,4,7,6,1};
        obj.array(arr);
        obj.odd(arr);
        obj.sum(arr);

    }
}
