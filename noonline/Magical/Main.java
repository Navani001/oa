import java.util.*;
class Main{
    public static int helper(int[] arr,int index){
        if(index>arr.length-2){
            return 0;
        }
        int skip=helper(arr,index+1);
        int first=0;
        int second=0;
        if(arr[index]==1 && arr[index+1]==2){
            int temp1=arr[index];
            int temp2=arr[index+1];
            arr[index]=2;
            arr[index+1]=3;
            first=1+helper(arr,index+2);
            arr[index]=temp1;
            arr[index+1]=temp2;
        }
        if(arr[index]==2 && arr[index+1]==1){
            int temp1=arr[index];
            int temp2=arr[index+1];
            arr[index]=3;
            arr[index+1]=2;
            second=1+helper(arr,index+1);
            arr[index]=temp1;
            arr[index+1]=temp2;
        }
        return Math.max(skip,Math.max(first,second));
    }
    public static int solve(String str) {
        String[] parts = str.split("Y", -1);
        List<Integer> lengths = new ArrayList<>();
        for (String s : parts) {
            lengths.add(s.length());
        }
        Collections.sort(lengths);
        int sum = 0;
        for (int i = 1; i < lengths.size(); i++) {
            sum += lengths.get(i);
        }
        return sum;
    }
//     Pick a substring XY, transform it into YZ, and gain one unit of magical power.
// Pick a substring YX, transform it into ZY, and gain one unit of magical power.
    public static void main(String[] args){
        String str="YYXXX";
        int[] arr=new int[str.length()];
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='X'){
                arr[i]=1;
            }else if(str.charAt(i)=='Y'){
                arr[i]=2;
            }else{
                arr[i]=3;
            }
            // System.out.println(arr)
        }
        System.out.println(solve(str));
        System.out.println(helper(arr,0));

    }
}