public class WaterBottle_2_2_oct {

    public static int maxBottlesDrunk(int numBottles, int numExchange) {
        int fullBottle = numBottles;
        int emptyBottle = 0;
        int bottlesDrunk = 0;
        while(fullBottle != 0 || emptyBottle >= numExchange){
            // Exchange 
            if(emptyBottle >= numExchange){
                fullBottle += 1;
                emptyBottle -= numExchange;
                numExchange++;
            }else if(fullBottle != 0) {
                // Drink
                emptyBottle += fullBottle;
                bottlesDrunk += fullBottle;
                fullBottle = 0;
            }
        }
        return bottlesDrunk;

    }

    public static void main(String[] args) {
        System.out.println(maxBottlesDrunk(13,6));
    }
}