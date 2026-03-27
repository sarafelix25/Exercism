public class Lasagna {

    private final int EXPECTED_MINUTES_IN_OVEN = 40;
    private final int QUANTITY = 2;
    
    public int expectedMinutesInOven() {
       return EXPECTED_MINUTES_IN_OVEN;
    }

    public int remainingMinutesInOven(int time)  {
        return expectedMinutesInOven() - time;
    }

    public int preparationTimeInMinutes(int quantity) {
        return quantity * QUANTITY;
    }

    public int totalTimeInMinutes(int quantity, int time) {
        return preparationTimeInMinutes(quantity) + time;
    }
    
}

