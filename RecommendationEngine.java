package WhatToEat;
import java.util.ArrayList;
import java.util.Random;

public class RecommendationEngine {

    private Random random = new Random();

    public Food getRecommendation(String mood) {

        ArrayList<Food> foods = FoodData.getFoodsByMood(mood);

        int index = random.nextInt(foods.size());

        return foods.get(index);
    }
}
