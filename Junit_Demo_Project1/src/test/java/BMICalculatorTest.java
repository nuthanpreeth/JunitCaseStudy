import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.p1.BMICalculator;
import org.p1.Coder;
import org.p1.ExceptionHandler;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

public class BMICalculatorTest {

    @Test
    void should_return_true_whenDiet_recommended() throws ExceptionHandler {

        // given
        double weight = 89.0;
        double height = 1.72;
        //when
        boolean recommended = BMICalculator.isDietRecommended(weight, height);
        //then
        assertTrue(recommended);

    }

    @Test
    void shouldReturn_false_whenDiet_NotRecommended() throws ExceptionHandler {
        double weight = 50.0;
        double height = 1.92;
        boolean recommended = BMICalculator.isDietRecommended(weight, height);
        assertFalse(recommended);
    }

    @Test
    void shouldThrow_Exception_withHeightZero() throws ExceptionHandler {
        double weight = 50.0;
        double height = 0.0;
        Executable executable = () -> BMICalculator.isDietRecommended(weight, height);
        assertThrows(ArithmeticException.class, executable);

        //Note: Junit should execute the test logic internally and then test it using executable (Lambda)
        //Executable = a way to hand over code to JUnit so it can execute and verify behavior (especially exceptions)
        // can be re-written as below
        assertThrows(ArithmeticException.class, () -> BMICalculator.isDietRecommended(weight, height));
    }

    @Test
    void should_ReturnWorstCoderwithBMI_when_CoderListNotEmpty() {
        //Given
        List<Coder> coders = new ArrayList<>();
        coders.add(new Coder(1.80, 60.0));
        coders.add(new Coder(1.82, 98.0));
        coders.add(new Coder(1.82, 64.7));

        //when
        Coder coderWithWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);

        //then
        assertAll(
                () -> assertEquals(1.80, coderWithWorstBMI.getHeight()),
                () -> assertEquals(98.0, coderWithWorstBMI.getWeight())
        );
    }

    @Test
    @DisplayName(">>>Sample test for BMI Coder") // can be used to method or class
    @Disabled // this method can be skipped during the test cases
    void should_returnNullWorstBMICoder_when_CoderIsEmpty() {
        List<Coder> coders = new ArrayList<>();

        Coder coderWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);

        assertNull(coderWorstBMI);
    }

    @Test
    void should_returnCorrectBMIScoreArray_when_coderListNotEmpty() {
        //given
        List<Coder> coders = new ArrayList<>();
        coders.add(new Coder(1.80, 60.0));
        coders.add(new Coder(1.82, 98.0));
        coders.add(new Coder(1.82, 64.7));
        double[] expected = {18.52, 29.59, 19.53};

        //when
        double[] bmiScores = BMICalculator.getBMIScores(coders);

        //then
        assertArrayEquals(expected, bmiScores);
    }


    private String environment = "Dev";

    //Performance testing
    @Test
    void shouldReturnCoderWithBMI1MS_When_CoderListHas100Elements() {
        //to make sure this method should be skipped as this is not in Dev region, In otherwords assumeTrue is used to skip a test if a condition is not met.
        assumeTrue(this.environment.equals("Prod"));
        //given
        List<Coder> coders = new ArrayList<>();
        for (int i = 0; i < 1000; i++)
            coders.add(new Coder(1.0 + i, 10.0 + i));
        assertTimeout(Duration.ofMillis(1), () -> BMICalculator.findCoderWithWorstBMI(coders));
    } // Here the method is taking 3ms to process the method hence the test case failed as the millis fixed to 1

    //Nested class is used to group related test cases inside a class by creating inner test classes.
    @Nested
    class DietPlannTestCases {

        @ParameterizedTest
        @ValueSource(doubles = {89.0, 95.0, 110.0})
            //passing the parameterized values
        void should_return_true_whenDiet_recommended_ParameterCase(Double coderWeight) throws ExceptionHandler {

            // given
            double weight = coderWeight; // any parmeterized values should be argument in Method Arguments and loads here
            double height = 1.72;
            //when
            boolean recommended = BMICalculator.isDietRecommended(weight, height);
            //then
            assertTrue(recommended);

        } // This works in case of single argument to be parsed in case of multiple arguments we need to go for MethodSource

        //Option with Method Source
        @ParameterizedTest
        @MethodSource("provideData")
        void should_return_true_whenDiet_recommended_MethodSource(Double weight, Double height) {

            boolean recommended = BMICalculator.isDietRecommended(weight, height);

            assertTrue(recommended);
        }

        static Stream<Arguments> provideData() {
            return Stream.of(
                    Arguments.of(89.0, 1.72),
                    Arguments.of(95.0, 1.75),
                    Arguments.of(110.0, 1.80)
            );
        }

        //Option 1: @CsvSource (simplest for multiple values)
        @ParameterizedTest(name = "weight={0},height={1}")
        // This gives the values being passed into the test cases each time it perform the testing
        @CsvSource({
                "89.0, 1.72",
                "95.0, 1.75",
                "110.0, 1.80"
        })
        void should_return_true_whenDiet_recommended(Double weight, Double height) {
            boolean recommended = BMICalculator.isDietRecommended(weight, height);
            assertTrue(recommended);
        }
    }
}
