class Solution {
    public int flipLights(int n, int presses) {
        if(n<2){
            return 2;
        }
        return n+presses;
        
    }
}