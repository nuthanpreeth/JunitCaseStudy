package org.p1;

public class DietPlan {
    private int calories;
    private int protien;
    private int fat;
    private int carbohydrates;

    public DietPlan(int calories, int carbohydrates, int fat, int protien) {
        this.calories = calories;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
        this.protien = protien;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public int getCarbohydrates() {
        return carbohydrates;
    }

    public void setCarbohydrates(int carbohydrates) {
        this.carbohydrates = carbohydrates;
    }

    public int getFat() {
        return fat;
    }

    public void setFat(int fat) {
        this.fat = fat;
    }

    public int getProtien() {
        return protien;
    }

    public void setProtien(int protien) {
        this.protien = protien;
    }

    @Override
    public String toString() {
        return "DietPlan{" +
                "calories=" + calories +
                ", protien=" + protien +
                ", fat=" + fat +
                ", carbohydrates=" + carbohydrates +
                '}';
    }
}
