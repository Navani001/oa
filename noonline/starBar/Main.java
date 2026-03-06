import java.util.*;

class Main{
    public static void main(String[] args){
Scanner scanner=new Scanner(System.in);
String str=scanner.next();
int num=scanner.nextInt();
int[] startIndex=new int[num];
int[] endIndex=new int[num];
for(int i=0;i<num;i++){
    startIndex[i]=scanner.nextInt();
}
for(int i=0;i<num;i++){
    endIndex[i]=scanner.nextInt();
}
Stack<Character> stack=new Stack<>();
for(int i=0;i<num;i++){
    int start=startIndex[i];
    int end=endIndex[i];
    int total=0;
    int flag=0;
    int cur=0;
    for(int j=start;j<=end;j++){
      char temp=str.charAt(j);
      if(temp=='*' && flag==1){
        cur++;
      }else if(temp=='|' && flag==1){
        total+=cur;
        cur=0;
      }else if(temp=='|'){
        flag=1;
      }
    }
    System.out.println(total);
}
    }
}