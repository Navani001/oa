import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int people=scanner.nextInt();
        String str=scanner.next();
        PriorityQueue<Integer> queue=new PriorityQueue<>((a,b)->b-a);
        int total=0;
        for(int i=0;i<people;i++){
            total+=Integer.valueOf(str.charAt(i)-'0');
            // System.out.println(Integer.valueOf(str.charAt(i)-'0'));
            queue.add(Integer.valueOf(str.charAt(i)-'0'));
        }
        int curtotal=0;
        int count=0;
        while(curtotal<total/2){
            curtotal+=queue.poll();
            count++;
        }
        System.out.println(curtotal);
    }
}