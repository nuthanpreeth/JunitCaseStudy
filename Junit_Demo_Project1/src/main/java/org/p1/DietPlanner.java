package org.p1;

import java.util.Calendar;

public class DietPlanner {
    private int protienPercentage;
    private int fatPercentage;
    private int carbohydratesPercentage;

    public DietPlanner(int protienPercentage,int fatPercentage, int carbohydratesPercentage) {
        super();
        if (protienPercentage + fatPercentage + carbohydratesPercentage != 100)
            throw new RuntimeException("Protien, fat and carbohydrates percentage must add up to 100");
        this.carbohydratesPercentage = carbohydratesPercentage;
        this.fatPercentage = fatPercentage;
        this.protienPercentage = protienPercentage;
    }

    public DietPlan calculateDiet(Coder coder) {
        int calories = this.calculateBMR(coder);
        int protien = this.calculateProtien(calories);
        int fat = this.calculateFat(calories);
        int carbohydrates = this.calculateCarbohydrates(calories);

        return new DietPlan(calories, protien, fat, carbohydrates);
    }

    private int calculateProtien(int bmr) {
        return (int) Math.round(bmr * protienPercentage / 400.0);
    }

    private int calculateFat(int bmr) {
        return (int) Math.round(bmr * fatPercentage / 900.0);
    }

    private int calculateCarbohydrates(int bmr) {
        return (int) Math.round(bmr * carbohydratesPercentage / 400.0);
    }

    private int calculateBMR(Coder code) {
        if (code.getGender() == Gender.MALE) {
            return (int) Math.round(
                    (66.5 + 13.8 * code.getWeight() + 5.0 * code.getHeight() * 100 - 6.8 * code.getAge()) * 1.2
            );
        }
        return (int) Math.round((655.1 + 9.6 * code.getWeight() + 1.9 * code.getHeight() * 100 - 4.7 * code.getAge()) * 1.2);
    }
}
