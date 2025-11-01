// 211721477 Omri Nahum

import java.util.Map;

/**
 * The Nand class represents a logical NAND operation in a binary expression.
 */
public class Nand extends BinaryExpression {

    /**
     * Constructs a Nand object with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     */
    public Nand(Expression left, Expression right) {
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
        return !(getLeft().evaluate(assignment) && getRight().evaluate(assignment));
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate() throws Exception {
        return !(getLeft().evaluate() && getRight().evaluate());
    }

    /**
     * Returns a string representation of the Nand expression.
     *
     * @return a string representation of the Nand expression
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " A " + getRight().toString() + ")";
    }

    /**
     * Creates a new instance of the Nand expression with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     * @return a new Nand expression instance
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new Nand(left, right);
    }

    /**
     * Converts the Nand expression to an equivalent Nand expression (identity function).
     *
     * @return the Nand expression itself
     */
    @Override
    public Expression nandify() {
        return new Nand(getLeft().nandify(), getRight().nandify());
    }

    /**
     * Converts the Nand expression to an equivalent Nor expression.
     *
     * @return the Norified expression
     */
    @Override
    public Expression norify() {
        // Applying De Morgan's laws for Nor transformation
        Expression e1 = new Nor(getLeft().norify(), getLeft().norify());
        Expression e2 = new Nor(getRight().norify(), getRight().norify());
        Expression e3 = new Nor(e1, e2);
        return new Nor(e3, e3);
    }

    /**
     * Simplifies the And expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x A 1 = ~x
        if (simpleRight.getVariables().isEmpty()) {
            try {
                if (simpleRight.evaluate()) {
                    return new Not(simpleLeft);
                }
                // x A 0 = 1
                return new Val(true);
            } catch (Exception ignored) {
                // Ignoring the exception- it means that it's not a var.
            }
        }
        // 1 A x = ~x
        if (simpleLeft.getVariables().isEmpty()) {
            try {
                if (simpleLeft.evaluate()) {
                    return new Not(simpleRight);
                }
                // 0 A x = 1
                return new Val(true);
            } catch (Exception ignored) {
            }
        }
        try {
            // x A x = ~x
            if (simpleLeft.toString().equals(simpleRight.toString())) {
                return new Not(simpleLeft);
            }
        } catch (Exception ignored) {
        }
        // If no simplification rules apply, return the original Nand expression
        return new Nand(simpleLeft, simpleRight);
    }
}
