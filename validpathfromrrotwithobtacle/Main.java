import java.util.*;

class Main {

    static int helper(HashMap<Integer,List<Integer>> tree,
                      Map<Integer,Integer> flags,
                      int m,
                      int root){

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{root, flags.get(root)});

        int count = 0;

        while(!q.isEmpty()){

            int[] cur = q.poll();
            int node = cur[0];
            int cons = cur[1];

            if(cons > m) continue;

            if(tree.get(node).size() == 0){
                count++;
                continue;
            }

            for(int child : tree.get(node)){

                int nextCons;

                if(flags.get(child) == 1)
                    nextCons = cons + 1;
                else
                    nextCons = 0;

                q.add(new int[]{child, nextCons});
            }
        }

        return count == 0 ? -1 : count;
    }

    public static void main(String[] args){

        int[][] edges = {
            {1,2},
            {1,3},
            {2,4},
            {2,5},
            {3,6}
        };

        Map<Integer,Integer> flags = Map.of(
            1,0,
            2,0,
            3,0,
            4,1,
            5,0,
            6,1
        );

        int m = 1;

        HashMap<Integer,List<Integer>> tree = new HashMap<>();

        for(Integer node : flags.keySet())
            tree.put(node,new ArrayList<>());

        HashSet<Integer> childSet = new HashSet<>();

        for(int[] e : edges){
            tree.get(e[0]).add(e[1]);
            childSet.add(e[1]);
        }

        int root = -1;

        for(Integer node : flags.keySet()){
            if(!childSet.contains(node)){
                root = node;
                break;
            }
        }

        System.out.println(helper(tree,flags,m,root));
    }
}