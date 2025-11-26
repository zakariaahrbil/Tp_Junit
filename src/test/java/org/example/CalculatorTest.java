package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.text.MessageFormat;
import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
class CalculatorTest {

    Calculator calculator = new Calculator();
    private static Instant startedAt;

    @BeforeAll
     static void initStartingTime(){
        System.out.println("Appel avant tous les tests");
        startedAt=Instant.now();
    }

    @AfterAll
     static void showTestDuration(){
        System.out.println("Appel apres tous les tests");
        Instant endedAt = Instant.now();
        long duration= Duration.between(startedAt,endedAt).toMillis();
        System.out.println(MessageFormat.format("Durée des tests : {0} ms", duration));
    }

    @BeforeEach
     void init() {
        calculator = new Calculator();
        System.out.println("methode executée avant chaque test");
    }

    @AfterEach
     void undefCalculator(){
        System.out.println("Appel apres chaque test");
        calculator=null;
    }



    @Test
    void add_shouldReturnSum_ofTwoPositiveNumbers(){
        //Arrange
        int a=2;
        int b=3;
        //Act
        int somme = calculator.add(a, b);
        //Assert
        assertThat(somme).isEqualTo(5);
    }

    @Test
     void subtract_shouldReturnDifference_ofTwoPositiveNumbers(){
        //Arrange
        int a=5;
        int b=3;
        //Act
        int difference = calculator.subtract(a, b);
        //Assert
        assertThat(difference).isEqualTo(2);
    }

    @Test
     void multiply_shouldReturnProduct_ofTwoPositiveNumbers(){
        //Arrange
        int a=4;
        int b=3;
        //Act
        int product = calculator.multiply(a, b);
        //Assert
        assertThat(product).isEqualTo(12);
    }

    @Test
     void divide_shouldReturnQuotient_ofTwoPositiveNumbers(){
        //Arrange
        int a=10;
        int b=2;
        //Act
        int quotient = calculator.divide(a, b);
        //Assert
        assertThat(quotient).isEqualTo(5);
    }

    @Test
    void divide_shouldThrowException_whenDividingByZero(){
        //Arrange
        int a=10;
        int b=0;
        //Act & Assert
        assertThatThrownBy(() -> calculator.divide(a, b))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest(name = "{0} + {1} doit etre egale à {2}")
    @CsvSource({"1,3,4", "100,90,190", "1000,2000,3000"})
     void add_shouldReturnSum_ofMultipleIntegeres(int arg1, int arg2, int
            expectResult)
    {
        // Arrange - Tout est pret
        //act
        int actualResult = calculator.add(arg1, arg2);
        //Assert
        assertThat(actualResult).isEqualTo(expectResult);
    }

    @ParameterizedTest(name = "{0}^{1} doit etre egale à {2}")
    @CsvSource({"2,3,8", "5,0,1", "0,5,0"})
    void powerToPositiveInteger(int arg1, int arg2, int expectResult)
    {
        assertThat(calculator.power(arg1, arg2)).isEqualTo(expectResult);
    }

    @Test
    void powerOfZeroToZero(){
        //Arrange
        int base=0;
        int exponent=0;
        //Act
        int result = calculator.power(base, exponent);
        //Assert
        assertThat(result).isEqualTo(1);
    }

    @Test
    void powerToNegativeInteger_shouldThrowException(){

        assertThatThrownBy(() -> calculator.power(2, -3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Exponent doit etre non-negative");
    }

    @ParameterizedTest(name = "{0} est-il pair ? {1}")
    @CsvSource({"2,true", "3,false", "0,true", "-4,true", "-5,false"})
    void isEven_shouldReturnTrueIfNumberIsEven(int number, boolean expectResult)
    {
        assertThat(calculator.isEven(number)).isEqualTo(expectResult);
    }

    @ParameterizedTest(name = "abs({0}) doit etre egale à {1}")
    @CsvSource({"5,5", "-3,3", "0,0"})
    void abs_shouldReturnPositiveValue_ofAnInteger(int number, int expectResult)
    {
        assertThat(calculator.absoluteValue(number)).isEqualTo(expectResult);
    }

    @ParameterizedTest(name = "modulo({0},{1}) doit etre egale à {2}")
    @CsvSource({"10,3,1", "15,5,0", "-7,3,-1"})
    void modulo_shouldReturnRemainder_ofTwoIntegers_bNonNull(int a, int b, int expectResult)
    {
        assertThat(calculator.modulo(a,b)).isEqualTo(expectResult);
    }

    @Test
    void modulo_shouldThrowException_whenDividingByZero(){
        //Arrange
        int a=10;
        int b=0;
        //Act & Assert
        assertThatThrownBy(() -> calculator.modulo(a, b))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
