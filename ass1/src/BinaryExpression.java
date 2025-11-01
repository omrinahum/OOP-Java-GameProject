// 211721477 Omri Nahum

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a binary expression, which has two sub-expressions.
 */
public abstract class BinaryExpression extends BaseExpression {

    private final Expression left; // The left sub-expression
    private final Expression right; // The right sub-expression

    /**
     * Constructs a BinaryExpression with the specified left and right sub-expressions.
     *
     * @param left  the left sub-expression
     * @param right the right sub-expression
     */
    public BinaryExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    /**
     * Retrieves the left sub-expression of this binary expression.
     *
     * @return the left sub-expression
     */
    protected Expression getLeft() {
        return left;
    }

    /**
     * Retrieves the right sub-expression of this binary expression.
     *
     * @return the right sub-expression
     */
    protected Expression getRight() {
        return right;
    }

    /**
     * Retrieves the variables present in both left and right sub-expressions.
     *
     * @return a list of variables in both sub-expressions
     */
    @Override
    public List<String> getVariables() {
        List<String> variables = new ArrayList<>();
        List<String> leftVars = left.getVariables();
        List<String> rightVars = right.getVariables();

        // Add variables from the left sub-expression (avoid duplicates)
        for (String var : leftVars) {
            if (!variables.contains(var)) {
                variables.add(var);
            }
        }

        // Add variables from the right sub-expression (avoid duplicates)
        for (String var : rightVars) {
            if (!variables.contains(var)) {
                variables.add(var);
            }
        }

        return variables;
    }

    /**
     * Assigns a new expression to a variable in both left and right sub-expressions.
     *
     * @param var        the variable to assign
     * @param expression the new expression to assign to the variable
     * @return a new binary expression with variables assigned
     */
    @Override
    public Expression assign(String var, Expression expression) {
        return createInstance(left.assign(var, expression), right.assign(var, expression));
    }

    /**
     * Creates a new instance of the binary expression with the specified left and right sub-expressions.
     *
     * @param left  the new left sub-expression
     * @param right the new right sub-expression
     * @return a new instance of the binary expression
     */
    protected abstract Expression createInstance(Expression left, Expression right);
}
