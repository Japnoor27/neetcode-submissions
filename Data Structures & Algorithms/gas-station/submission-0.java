class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total_gas=0,total_cost=0;
        for(int i=0;i<gas.length;i++){
            total_gas+=gas[i];
            total_cost+=cost[i];
        }
        if(total_gas<total_cost) return -1;
        int total=0,tank=0,cnt=0;
        for(int i=0;i<gas.length;i++){
            int diff=gas[i]-cost[i];
            tank+=diff;
            //tank-=diff;
            if(tank<0){
               cnt=i+1;
                tank=0;
            }
        }
   
        return cnt;
    }
}
