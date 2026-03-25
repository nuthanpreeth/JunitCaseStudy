package org.p1;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {

        Coder coder = new Coder(25, Gender.MALE, 1.75, 85);

        double[] bmiScores = BMICalculator.getBMIScores(Arrays.asList(coder));
        System.out.println("BMI: " + bmiScores[0]);

        DietPlanner planner = new DietPlanner(50, 30, 20);
        DietPlan plan = planner.calculateDiet(coder);

        System.out.println(plan);
    }
}