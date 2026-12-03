class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        int i=0;
        if(bills[0] == 10 || bills[0] == 20) return false;
        while(i < bills.length){
            if(bills[i] == 5){
                five++;
            }
            else if(bills[i] == 10){
                if(five >= 1){
                    five--;
                    ten++;
                }
                else return false;
            }
            else {
                if(ten >= 1 && five >= 1){
                    ten--;
                    five--;
                }
                else if(five >= 3){
                    five -= 3;
                }
                else return false;
            }
            i++;
        }
        return true;
    }
}