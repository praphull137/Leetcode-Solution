class Solution {
    public int findTheWinner(int n, int k) {
        if(n ==1) return n;


        // using Queue
        // Queue<Integer> q = new LinkedList<>();
        // for(int i =1; i<=n; i++){
        //         q.add(i);
        //     }
        
        // while(q.size() >1){
        //     for(int i =1; i<=k-1; i++){
        //         q.add(q.remove());
        //     }
        //     q.remove();
        // }
        // return q.peek();



        // Using Array
        int winner = 0;
          for (int i = 1; i <= n; i++) 
          {
            winner = (winner + k) % i;
          }
           return winner + 1;
    }
}