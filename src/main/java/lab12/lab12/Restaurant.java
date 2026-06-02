package lab12.lab12;

import java.util.concurrent.atomic.AtomicLong;

public class Restaurant {

    private static final Restaurant restaurant;

    private final AtomicLong usedWater;

    static {
        restaurant = new Restaurant();
    }

    private Restaurant() {
        this.usedWater = new AtomicLong(0);
    }

    public static Restaurant getRestaurant() {
        return restaurant;
    }

    public void washHands() {
        for(int i = 0; i < 1000; i++) {

            this.usedWater.incrementAndGet();
        }
    }

    public void washDishes() {
        for(int i = 0; i < 1000; i++) {
            this.usedWater.incrementAndGet();
        }
    }

    public long getUsedWater() {
        return usedWater.get();
    }
}