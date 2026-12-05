
package DesignPattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Pattern 15: Interpreter Pattern
 * Parse and evaluate simple addition and subtraction expressions.
 */

public class InterpreterPatternDemo {

    // Expression interface
    interface Expression {
        int interpret();
    }

    // Expression for addition
    static class AddExpression implements Expression {

        private Expression left;
        private Expression right;

        public AddExpression(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public int interpret() {
            return left.interpret() + right.interpret();
        }
    }

    // Expression for subtraction
    static class SubExpression implements Expression {

        private Expression left;
        private Expression right;

        public SubExpression(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public int interpret() {
            return left.interpret() - right.interpret();
        }
    }

    // Expression representing a number
    static class NumberExpression implements Expression {

        private int number;

        public NumberExpression(int number) {
            this.number = number;
        }

        @Override
        public int interpret() {
            return number;
        }
    }

    // Parse input and create the appropriate expression
    public static Expression parseExpression(String input) {

        Pattern pattern = Pattern.compile(
                "\\s*(-?\\d+)\\s*([+-])\\s*(-?\\d+)\\s*"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            throw new IllegalArgumentException(
                    "Invalid expression: " + input
            );
        }

        int firstNumber = Integer.parseInt(matcher.group(1));
        String operator = matcher.group(2);
        int secondNumber = Integer.parseInt(matcher.group(3));

        Expression left = new NumberExpression(firstNumber);
        Expression right = new NumberExpression(secondNumber);

        if (operator.equals("+")) {
            return new AddExpression(left, right);
        } else {
            return new SubExpression(left, right);
        }
    }

    // Main method
    public static void main(String[] args) {

        String input1 = "10 + 5";
        Expression expression1 = parseExpression(input1);

        System.out.println(
                input1 + " = " + expression1.interpret()
        );

        String input2 = "20 - 8";
        Expression expression2 = parseExpression(input2);

        System.out.println(
                input2 + " = " + expression2.interpret()
        );

        String input3 = "-5 + 10";
        Expression expression3 = parseExpression(input3);

        System.out.println(
                input3 + " = " + expression3.interpret()
        );
    }
}
