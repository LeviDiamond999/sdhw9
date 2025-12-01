import java.util.Stack;

import java.util.LinkedList;
/*
Remember that stacks/queues/linkedlists all work super similarly to arraylists, so i bet you $10 you could reference earlier HW if you get stuck....
1. Take the stack I created and find the maximum and minimum value
2. Find out how many elements were in the stack
3. Find the middle value of the linkedlist I created
4. Implement a real life example of any of the structures and do at least 3 operations to it
*/
public class App {
    public static void main(String[] args) {
        Stack<Integer> stax = new Stack<>();
        
        stax.push(70);
        stax.push(34);
        stax.push(807);
        stax.push(61);
        stax.push(28);
        stax.push(563);
        stax.push(492);
        stax.push(386);
        int max = 0;
        for(int i =0 ;i< stax.size();i++){
            for (int j = 0; j<stax.size()-1;j++){
                if(stax.get(i)>stax.get(j)){
                    if(stax.get(i)>max){
                        max = stax.get(i);
                    }
                }
            }
            }
            System.out.println(max);


        int min=stax.getFirst();
        for(int k =0 ;k< stax.size();k++){
            for (int l = 0; l<stax.size()-1;l++){
                if(stax.get(k)<stax.get(l)){
                    if(stax.get(k)<min){
                        min = stax.get(k);
                        }
                    }
                }
                }
            System.out.println(min);

        
        System.out.println("stack length = "+ stax.size());
        
        
        LinkedList<Integer> linky = new LinkedList<>();

        linky.add(10);
        linky.add(20);
        linky.add(30);
        linky.add(40);
        linky.add(50);

        int mid = (linky.size())/2;
        System.out.println(linky.get(mid));

        //im creating a list of orders at a deli
        Stack <Integer> stak = new Stack<>();
        stak.push(233);
        stak.push(234);
        stak.push(235);
        stak.push(236);
        stak.push(237);

        System.out.println(stak); //printing the order numbers
        System.out.println(stak.peek());//sees what the last order is

        //cancels the last order if the order will be completed after closing time
        stak.pop();

    }
}
