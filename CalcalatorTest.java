package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    @Test
    void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testSubtract() {
        Calculator calc = new Calculator();
        assertEquals(1, calc.subtract(3, 2));
    }
}
4. Commit with message: Added CalculatorTest.java.

package com.example;  
-Groups this file under the package com.example.

import org.junit.jupiter.api.Test;  
- Brings in the @Test feature from JUnit 5.

import static org.junit.jupiter.api.Assertions.assertEquals;  
- Lets us use assertEquals() to compare expected and actual results.

public class CalculatorTest {  
- Defines a test class named CalculatorTest.

    @Test  
-Marks the next method as a test case.

    void testAdd() {  
- Creates a method to test the add function.

        Calculator calc = new Calculator();  
- Makes a Calculator object to use in tests.

        assertEquals(5, calc.add(2, 3));  
- Checks if 2 + 3 really equals 5.
    }  
- Ends the testAdd method.

    @Test  
- Marks another method as a test case.

    void testSubtract() {  
- Creates a method to test the subtract function.

        Calculator calc = new Calculator();  
-Makes another Calculator object for this test.

        assertEquals(1, calc.subtract(3, 2));  
-Checks if 3 - 2 really equals 1.

    }  
}  
