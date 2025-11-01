// 211721477 Omri Nahum

import java.util.List;
import java.util.Map;

/**
 * The Nor class represents a logical NOR operation in a binary expression.
 */
public class Nor extends BinaryExpression {

    /**
     * Constructs a Nor object with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     */
    public Nor(Expression left, Expression right) {
        super(left, right);
    }

    /**
     * Evaluates the expression using the provided variable assignment.
     *
     * @param assignment the variable assignment
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate(Map<String, Boolean> assignment) throws Exception {
        return !(getLeft().evaluate(assignment) || getRight().evaluate(assignment));
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate() throws Exception {
        return !(getLeft().evaluate() || getRight().evaluate());
    }

    /**
     * Returns a list of variables in the expression.
     *
     * @return a list of variables in the expression
     */
    @Override
    public List<String> getVariables() {
        List<String> variables = getLeft().getVariables();
        variables.addAll(getRight().getVariables());
        return variables;
    }

    /**
     * Returns a string representation of the Nor expression.
     *
     * @return a string representation of the Nor expression
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " V " + getRight().toString() + ")";
    }

    /**
     * Assigns a given variable in the expression with a new expression.
     *
     * @param var        the variable to assign
     * @param expression the new expression to assign to the variable
     * @return a new Nor expression with the variable assigned
     */
    @Override
    public Expression assign(String var, Expression expression) {
        return new Nor(getLeft().assign(var, expression), getRight().assign(var, expression));
    }

    /**
     * Creates a new instance of the Nor expression with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     * @return a new Nor expression instance
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new Nor(left, right);
    }

    /**
     * Converts the Nor expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        // Applying De Morgan's laws for Nand transformation
        Expression e1 = new Nand(getLeft().nandify(), getLeft().nandify());
        Expression e2 = new Nand(getRight().nandify(), getRight().nandify());
        return new Nand(new Nand(e1, e2), new Nand(e2, e1));
    }

    /**
     * Converts the Nor expression to an equivalent Nor expression (identity function).
     *
     * @return the Nor expression itself
     */
    @Override
    public Expression norify() {
        return new Nor(getLeft().norify(), getRight().norify());
    }

    /**
     * Simplifies the Nor expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x V 1 = 0
        if (simpleRight.getVariables().isEmpty()) {
            try {
                if (simpleRight.evaluate()) {
                    return new Val(false);
                }
                // x V 0 = ~x
                return new Not(simpleLeft);
            } catch (Exception ignored) {
                // Ignoring the exception- it means that it's not a var.
            }
        }
        // 1 A x = 0
        if (simpleLeft.getVariables().isEmpty()) {
            try {
                if (simpleLeft.evaluate()) {
                    return new Val(false);
                }
                // 0 V x = ~x
                return new Not(simpleRight);
            } catch (Exception ignored) {
            }
        }
        // x V x = ~x
        if (simpleLeft.toString().equals(simpleRight.toString())) {
            return new Not(simpleLeft);
        }
        // If no simplification rules apply, return the original Nor expression
        return new Nor(simpleLeft, simpleRight);
    }
}

