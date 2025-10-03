class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int exchangeBottles = 0;
        int drunkBottles = numBottles;
        while(numBottles+exchangeBottles >= numExchange){
            if(numBottles >= numExchange){
                numBottles = numBottles - numExchange;
                numExchange++;
                exchangeBottles++;
                drunkBottles++;
            }else{
                numBottles = numBottles + exchangeBottles;
                exchangeBottles = 0;
            }
        }
        return drunkBottles; 
    }
}
