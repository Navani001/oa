import java.util.*;
class Main{
    public static void main(String[] args){
        String str="abc";
        int start=-1;
        for(int i=str.length()-1;i>0;i--){
            if(str.charAt(i)>str.charAt(i-1)){
                start=i-1;
                break;
            }
        }
        if(start==-1){
            System.out.println("not possible");
            return;
        }
        System.out.println(start);
        int min=start+1;
        for(int i=start+1;i<str.length();i++){
            if(str.charAt(min)>str.charAt(i) && str.charAt(start)<str.charAt(i)){
                min=i;
            }
        }
        System.out.println(str.substring(0,start)+str.charAt(min));
        System.out.println(min);
    }
}