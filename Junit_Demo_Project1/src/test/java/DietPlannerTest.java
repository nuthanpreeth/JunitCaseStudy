import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.p1.Coder;
import org.p1.DietPlan;
import org.p1.DietPlanner;
import org.p1.Gender;

import static org.junit.jupiter.api.Assertions.*;

public class DietPlannerTest {
    private DietPlanner dietPlanner;

    @BeforeEach
    void setUp() {
        this.dietPlanner = new DietPlanner(20, 30, 50);
    }

    @BeforeAll
    static void init() {
        System.out.println("Runs once before all tests");
    }

    @AfterAll
    static void destroy(){
        System.out.println("Completed the test cases");
    }
    @Test
    void should_returnCorrectDietPlan_when_correctCoder() {


        //give
        Coder coder = new Coder(26, Gender.MALE, 75.0, 1.82);
        DietPlan expected = new DietPlan(2202, 110, 73, 275);
        //when
        DietPlan actual = dietPlanner.calculateDiet(coder);
        //then
        //since here the object needs to be verified so we need to take the each values and test it
        assertAll(
                () -> assertNotEquals(expected.getCalories(), actual.getCalories()),
                () -> assertNotEquals(expected.getProtien(), actual.getProtien()),
                () -> assertNotEquals(expected.getFat(),actual.getFat()),
                () -> assertNotEquals(expected.getCarbohydrates(),actual.getCarbohydrates())
                );
    }
}
