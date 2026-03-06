import java.util.*;

class Main{
    static int res=0;
   public static void helper(Map<Integer, Integer> flags,
                          Map<Integer,List<Integer>> graph,
                          int m,int obs,int node){

    List<Integer> nei = graph.getOrDefault(node,new ArrayList<>());

    int curObs;
    if(flags.get(node)==0){
        curObs = 0;
    }else{
        curObs = obs + 1;
    }
    if(curObs > m) return;
    if(nei.size()==0){
        res++;
        return;
    }
    for(int next : nei){
        helper(flags,graph,m,curObs,next);
    }
}
    public static void main(String[] args){
     int[][] edges = {
    {1, 2},
    {1, 3}
};

Map<Integer, Integer> flags = Map.of(
    1, 1,
    2, 0,
    3, 0
);

int m = 1;
        Map<Integer,List<Integer>> graph=new HashMap<>();
        Set<Integer> children=new HashSet<>();
        for(int i=0;i<edges.length;i++){
            graph.putIfAbsent(edges[i][0],new ArrayList<>());
            // graph.putIfAbsent(edges[i][0],new ArrayList<>());
            graph.get(edges[i][0]).add(edges[i][1]);
            children.add(edges[i][1]);
        }
        Integer parent=1;
        for(Integer node:new ArrayList<Integer>(flags.keySet())){
            if(!children.contains(node)){
                parent=node;
                break;
            }
        }
        helper(flags,graph,m,0,parent);
        System.out.println(res);
    }
}