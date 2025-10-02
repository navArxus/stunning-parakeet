class WaterBottle_1_1_oct{

    
    public static int numWaterBottles(int numBottles, int numExchange) {
        int totalFilled = numBottles;
        int filledBottle = numBottles;
        int emptyBottle = 0;
        while((filledBottle + emptyBottle) >= numExchange) {
            // Pele
            emptyBottle += filledBottle;
            filledBottle = 0;
            filledBottle = emptyBottle / numExchange;
            totalFilled += filledBottle;
            int remaningEmptyBottle= emptyBottle % numExchange;
            emptyBottle = remaningEmptyBottle;

        }
        return totalFilled;

    }


    public static void main(String[] args) {
        System.out.println(numWaterBottles(15,4));
    }
}