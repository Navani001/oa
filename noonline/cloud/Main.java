import java.util.*;
class Main{
    public static void edgesUpdate(HashMap<String,Integer> has,int weight,int start,int end){
        while(start!=end){
            if(start>end){
                int temp=has.getOrDefault(start+":"+(start/2),0);
                has.put(start+":"+(start/2),temp+weight);
                has.put((start/2)+":"+start,temp+weight);
                start=start/2;
            }else{
                int temp=has.getOrDefault(end/2+":"+end,0);
                has.put(end/2+":"+end,temp+weight);
                has.put(end+":"+(end/2),temp+weight);
                end=end/2;
            }
        }
    }
    public static int edgeWeight(HashMap<String,Integer> has,int start,int end){
        int ret=0;
        while(start!=end){
            if(start>end){
                if(has.containsKey(start+":"+(start/2))){
                    ret+=has.get(start+":"+(start/2));
                }else if (has.containsKey(start/2+":"+(start))){
                    ret+=has.get(start/2+":"+(start));
                }
                start=start/2;
            }else{
                 if(has.containsKey(end/2+":"+end)){
                    ret+=has.get(end/2+":"+end);
                }else if (has.containsKey(end+":"+(end/2))){
                    ret+=has.get(end+":"+(end/2));
                }
                
                end=end/2;
            }
        }
        return ret;
    }
    public static void main(String args[]){
        HashMap<String,Integer> has=new HashMap<>();
        int[][] queries = {
            {1, 3, 4, 20},
            {1, 4, 1, 2},
            {1, 3, 6, 8},
            {2, 4, 3, 0},
            {1, 6, 1, 40},
            {2, 3, 7, 0},
            {2, 2, 4, 0}
        };
        for(int i=0;i<queries.length;i++){
            if(queries[i][0]==1){
                edgesUpdate(has,queries[i][3],queries[i][1],queries[i][2]);
                System.out.println(has);
            }else{
                System.out.println(edgeWeight(has,queries[i][1],queries[i][2]));
            }
        }

    }
}