import java.util.List;
import java.util.Map;

/**
 * Abstract base class implementing common methods for expressions.
 * Implements the Expression interface.
 */
public abstract class BaseExpression implements Expression {

    /**
     * Evaluates the expression using the provided variable assignment.
     *
     * @param assignment the variable assignment
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable or encounters evaluation error
     */
    @Override
    public abstract Boolean evaluate(Map<String, Boolean> assignment) throws Exception;

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable or encounters evaluation error
     */
    @Override
    public abstract Boolean evaluate() throws Exception;

    /**
     * Retrieves the variables present in the expression.
     *
     * @return a list of variables in the expression
     */
    @Override
    public abstract List<String> getVariables();

    /**
     * Returns a string representation of the expression.
     *
     * @return a string representation of the expression
     */
    @Override
    public abstract String toString();

    /**
     * Assigns a new expression to a variable in the expression.
     *
     * @param var        the variable to assign
     * @param expression the new expression to assign to the variable
     * @return a new expression with the variable assigned
     */
    @Override
    public abstract Expression assign(String var, Expression expression);
}
