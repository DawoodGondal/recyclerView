package models;

public class FoodModel {
    private int foodImage;
    private String foodName;

    // Constructor
    public FoodModel(int foodImage, String foodName) {
        this.foodImage = foodImage;
        this.foodName = foodName;
    }

    // Getter and Setter for Image
    public int getFoodImage() {
        return foodImage;
    }

    public void setFoodImage(int foodImage) {
        this.foodImage = foodImage;
    }

    // Getter and Setter for Name
    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }
}