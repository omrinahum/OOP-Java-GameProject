// 211721477 Omri Nahum

import java.util.List;
import java.util.Map;

/**
 * Interface representing a logical expression.
 */
public interface Expression {

    /**
     * Evaluate the expression using the variable values provided
     * in the assignment, and return the result.
     * If the expression contains a variable which is not in the assignment, an exception is thrown.
     *
     * @param assignment A map of variable values.
     * @return The result of the evaluation.
     * @throws Exception If a variable in the expression is not found in the assignment.
     */
    Boolean evaluate(Map<String, Boolean> assignment) throws Exception;

    /**
     * Evaluate the expression without any variable values provided,
     * and return the result.
     *
     * @return The result of the evaluation.
     * @throws Exception If evaluation fails.
     */
    Boolean evaluate() throws Exception;

    /**
     * Returns a list of the variables in the expression.
     *
     * @return A list of variable names.
     */
    List<String> getVariables();

    /**
     * Returns a nice string representation of the expression.
     *
     * @return A string representation of the expression.
     */
    @Override
    String toString();

    /**
     * Returns a new expression in which all occurrences of the variable
     * var are replaced with the provided expression (Does not modify the
     * current expression).
     *
     * @param var The variable to replace.
     * @param expression The expression to replace the variable with.
     * @return A new expression with the variable replaced.
     */
    Expression assign(String var, Expression expression);

    /**
     * Returns the expression tree resulting from converting all the operations to the
     * logical Nand operation.
     *
     * @return The nandified expression.
     */
    Expression nandify();

    /**
     * Returns the expression tree resulting from converting all the operations to the
     * logical Nor operation.
     *
     * @return The norified expression.
     */
    Expression norify();

    /**
     * Returns a simplified version of the current expression.
     *
     * @return The simplified expression.
     */
    Expression simplify();
}

