public class Lasagna {

    public int expectedMinutesInOven() {
       return 40;
    }

    public int remainingMinutesInOven(int time)  {
        return expectedMinutesInOven() - time;
    }

    public int preparationTimeInMinutes(int quantity) {
        return quantity * 2;
    }

    public int totalTimeInMinutes(int quantity, int time) {
        return preparationTimeInMinutes(quantity) + time;
    }
    
}

