import java.util.*;
class Main{
    public static void main(String[] arg){
      long W = 15;

int[] warr = {5};
int[] refill = {3};
        int start=1;
        int end=Integer.MAX_VALUE;
        int ans=-1;
        while(start<=end){
            int mid=((start+(end-start)/2));
       
            long total=0;
            for(int i=0;i<warr.length;i++){
                total+=((long)warr[i]*((mid/refill[i])+1));
                if(total>=W) {
                    ans=mid;
                    end=mid-1;
                    break;
                }
            }
            if(total>=W){
                 ans=mid;
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        System.out.println(ans);
    }
}

