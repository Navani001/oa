import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int[] arr=new int[4];
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int start=0;
        int end=1000;
        while(start<=end){
            int amount=start+(end-start)/2;
            int sum=0;
            for(int i=0;i<n;i++){
                sum+=arr[i];
                if(sum<0){
                    start
                }

            }
        }
    }
}