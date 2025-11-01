// 211721477 Omri Nahum

import java.util.List;

/**
 * Abstract class representing a unary expression, which has a single sub-expression.
 */
public abstract class UnaryExpression extends BaseExpression {

    private final Expression exp; // The single sub-expression

    /**
     * Constructs a UnaryExpression with the specified sub-expression.
     *
     * @param exp the sub-expression
     */
    public UnaryExpression(Expression exp) {
        this.exp = exp;
    }

    /**
     * Retrieves the sub-expression of this unary expression.
     *
     * @return the sub-expression
     */
    protected Expression getExp() {
        return exp;
    }

    /**
     * Retrieves the variables present in the sub-expression.
     *
     * @return a list of variables in the sub-expression
     */
    @Override
    public List<String> getVariables() {
        return exp.getVariables();
    }

    /**
     * Assigns a new expression to a variable in the sub-expression.
     *
     * @param var        the variable to assign
     * @param expression the new expression to assign to the variable
     * @return a new unary expression with the variable assigned
     */
    @Override
    public Expression assign(String var, Expression expression) {
        return createInstance(exp.assign(var, expression));
    }

    /**
     * Creates a new instance of the unary expression with the specified sub-expression.
     *
     * @param exp the new sub-expression
     * @return a new instance of the unary expression
     */
    protected abstract Expression createInstance(Expression exp);
}

