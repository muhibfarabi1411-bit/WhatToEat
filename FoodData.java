package WhatToEat;
import java.util.ArrayList;

public class FoodData {

    public static ArrayList<Food> getFoodsByMood(String mood) {

        ArrayList<Food> foods = new ArrayList<>();

        switch (mood) {

            case "Craving Manis":
                foods.add(new Food("Bingsu", mood));
                foods.add(new Food("Tealive", mood));
                foods.add(new Food("Cendol", mood));
                foods.add(new Food("ABC", mood));
                foods.add(new Food("Dubai Chewy Cookies", mood));
                foods.add(new Food("Ice Cream", mood));
                foods.add(new Food("Chocolate Cake", mood));
                foods.add(new Food("Donut", mood));
                foods.add(new Food("Waffle Nutella", mood));
                foods.add(new Food("Mango Sticky Rice", mood));
                break;

            case "Nak Nasi":
                foods.add(new Food("Nasi Kandar", mood));
                foods.add(new Food("Nasi Goreng USA", mood));
                foods.add(new Food("Nasi Sup Daging", mood));
                foods.add(new Food("Nasi Arab", mood));
                foods.add(new Food("Nasi Ayam", mood));
                foods.add(new Food("Nasi Kukus", mood));
                foods.add(new Food("Nasi Lemak", mood));
                foods.add(new Food("Nasi Kerabu", mood));
                foods.add(new Food("Nasi Tomato", mood));
                foods.add(new Food("Nasi Goreng Kampung", mood));
                break;

            case "Fast Food":
                foods.add(new Food("McDonald's", mood));
                foods.add(new Food("KFC", mood));
                foods.add(new Food("Burger King", mood));
                foods.add(new Food("Texas Chicken", mood));
                foods.add(new Food("Marrybrown", mood));
                foods.add(new Food("Subway", mood));
                foods.add(new Food("Domino's Pizza", mood));
                foods.add(new Food("Pizza Hut", mood));
                foods.add(new Food("A&W", mood));
                foods.add(new Food("Five Guys", mood));
                break;

            case "Nak Ngopi":
                foods.add(new Food("ZUS Coffee", mood));
                foods.add(new Food("Kenangan Coffee", mood));
                foods.add(new Food("Starbucks", mood));
                foods.add(new Food("Luckin Coffee", mood));
                foods.add(new Food("Richiamo Coffee", mood));
                foods.add(new Food("Bask Bear Coffee", mood));
                foods.add(new Food("Coffee Bean", mood));
                foods.add(new Food("Gigi Coffee", mood));
                foods.add(new Food("San Francisco Coffee", mood));
                foods.add(new Food("Dunkin Coffee", mood));
                break;

            case "Kudap-Kudap":
                foods.add(new Food("Keropok Lekor", mood));
                foods.add(new Food("French Fries", mood));
                foods.add(new Food("Popcorn Chicken", mood));
                foods.add(new Food("Takoyaki", mood));
                foods.add(new Food("Waffle", mood));
                foods.add(new Food("Corn Dog", mood));
                foods.add(new Food("Onion Rings", mood));
                foods.add(new Food("Chicken Nuggets", mood));
                foods.add(new Food("Samosa", mood));
                foods.add(new Food("Curry Puff", mood));
                break;
        }

        return foods;
    }
}