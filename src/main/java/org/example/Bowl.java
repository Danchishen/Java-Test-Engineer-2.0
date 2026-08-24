package org.example;

public class Bowl {
    private int foodAmount;

    public Bowl(int initialFood){
        if(initialFood < 0){
            this.foodAmount = 0;
        } else {
            this.foodAmount = initialFood;
        }
    }

    public void addFood(int amount) {
        if (amount > 0) {
            this.foodAmount += amount;
        }
    }

    public boolean decreaseFood(int amount) {
        if (amount <= foodAmount) {
            this.foodAmount -= amount;
            return true;
        }
        return false;
    }

    public int getFoodAmount() {
        return foodAmount;
    }
}
