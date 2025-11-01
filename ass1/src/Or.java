// 211721477 Omri Nahum

import java.util.Map;

/**
 * The Or class represents a logical OR operation in a binary expression.
 */
public class Or extends BinaryExpression {

    /**
     * Constructs an Or object with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     */
    public Or(Expression left, Expression right) {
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
        return getLeft().evaluate(assignment) || getRight().evaluate(assignment);
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate() throws Exception {
        return getLeft().evaluate() || getRight().evaluate();
    }

    /**
     * Returns a string representation of the Or expression.
     *
     * @return a string representation of the Or expression
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " | " + getRight().toString() + ")";
    }

    /**
     * Creates a new instance of the Or expression with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     * @return a new Or expression instance
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new Or(left, right);
    }

    /**
     * Converts the Or expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        Expression e1 = new Nand(getLeft().nandify(), getLeft().nandify());
        Expression e2 = new Nand(getRight().nandify(), getRight().nandify());
        return new Nand(e1, e2);
    }

    /**
     * Converts the Or expression to an equivalent Nor expression.
     *
     * @return the Norified expression
     */
    @Override
    public Expression norify() {
        Expression e1 = new Nor(getLeft().norify(), getRight().norify());
        return new Nor(e1, e1);
    }

    /**
     * Simplifies the Or expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x | 1 = 1
        if (simpleRight.getVariables().isEmpty()) {
            try {
                if (simpleRight.evaluate()) {
                    return new Val(true);
                }
                // x | 0 = x
                return simpleLeft;
            } catch (Exception ignored) {
                // Ignoring the exception- it means that it's not a var.
            }
        }
        // 1 | x = x
        if (simpleLeft.getVariables().isEmpty()) {
            try {
                if (simpleLeft.evaluate()) {
                    return new Val(true);
                }
                // 0 | x = x
                return simpleRight;
            } catch (Exception ignored) {
            }
        }
        // x | x = x
        if (simpleLeft.toString().equals(simpleRight.toString())) {
            return simpleLeft;
        }
        // If no simplification rules apply, return the original Or expression
        return new Or(simpleLeft, simpleRight);
    }
}
