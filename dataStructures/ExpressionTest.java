package dataStructures;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpressionTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
    private String captureRunnableOutput(Runnable r) {
        outContent.reset();
        r.run();
        return outContent.toString().trim();
    }

    @Test
    void constructor_invalidType_shouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Expression("a b +", "unknown"));
    }


    @Test
    void postfix_build_printsCorrectForms() {
        Expression expr = new Expression("a b + c *", "postfix");

        String infix = captureRunnableOutput(expr::printInfix);
        String prefix = captureRunnableOutput(expr::printPrefix);
        String postfix = captureRunnableOutput(expr::printPostfix);

        assertEquals("((a + b) * c)", infix);

        assertEquals("* + a b c", prefix);
        assertEquals("a b + c *", postfix);
    }

    @Test
    void infix_build_respectsParenthesesAndPrecedence() {
        Expression expr = new Expression("( a + b ) * c", "infix");

        String infix = captureRunnableOutput(expr::printInfix);
        String prefix = captureRunnableOutput(expr::printPrefix);
        String postfix = captureRunnableOutput(expr::printPostfix);

        assertEquals("((a + b) * c)", infix);
        assertEquals("* + a b c", prefix);
        assertEquals("a b + c *", postfix);
    }

    @Test
    void prefix_build_printsCorrectForms() {
        Expression expr = new Expression("* + a b c", "prefix");

        String infix = captureRunnableOutput(expr::printInfix);
        String prefix = captureRunnableOutput(expr::printPrefix);
        String postfix = captureRunnableOutput(expr::printPostfix);

        assertEquals("((a + b) * c)", infix);
        assertEquals("* + a b c", prefix);
        assertEquals("a b + c *", postfix);
    }


    @Test
    void evaluate_numericPostfix_shouldReturnCorrectValue() {
        // 2 3 * 4 +  =>  (2*3)+4 = 10
        Expression expr = new Expression("2 3 * 4 +", "postfix");

        double val = expr.evaluate();
        assertEquals(10.0, val, 1e-9);
    }

    @Test
    void evaluate_divideByZero_shouldThrow() {
        // 4 0 / => 4/0
        Expression expr = new Expression("4 0 /", "postfix");
        assertThrows(ArithmeticException.class, expr::evaluate);
    }

    @Test
    void printTree_shouldContainRootOperator() {
        Expression expr = new Expression("a b + c *", "postfix");
        String tree = captureRunnableOutput(expr::printTree);
        assertTrue(tree.startsWith("*"));
    }
}
