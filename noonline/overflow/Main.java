import java.util.*;

class Main {

    public static void main(String[] args) {

       String[] test = {
    "repeat 3",
    "increment",
    "repeat 2",
    "increment",
    "conclude",
    "conclude"
};

        long limit =(1L<<32)-1;
        long z = 0;
        Stack<Long> stack=new Stack<>();
        stack.push(1L);
       for(int i=0;i<test.length;i++){
        if(test[i].charAt(0)=='r'){
            int num=Integer.valueOf(test[i].split(" ")[1]);
            long newCom=stack.peek()*num;
            if(newCom>limit){
                newCom=limit+1;
            }
            stack.push(newCom);
        }else if(test[i].charAt(0)=='i'){
            z+=stack.peek();
            if(z>limit){
                System.out.println("Overflow");
            }
        }else{
            stack.pop();
        }
       }
        System.out.println(z);
    }
}