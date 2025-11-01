// 211721477 Omri Nahum
import java.util.Map;

/**
 * The And class represents a logical AND operation in a binary expression.
 */
public class And extends BinaryExpression {

    /**
     * Constructs an And object with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     */
    public And(Expression left, Expression right) {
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
        return getLeft().evaluate(assignment) && getRight().evaluate(assignment);
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate() throws Exception {
        return getLeft().evaluate() && getRight().evaluate();
    }

    /**
     * Returns a string representation of the And expression.
     *
     * @return a string representation of the And expression
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " & " + getRight().toString() + ")";
    }

    /**
     * Creates a new instance of the And expression with the specified left and right expressions.
     *
     * @param left  the left expression
     * @param right the right expression
     * @return a new And expression instance
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new And(left, right);
    }

    /**
     * Converts the And expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        Expression e1 = new Nand(getLeft().nandify(), getRight().nandify());
        return new Nand(e1, e1);
    }

    /**
     * Converts the And expression to an equivalent Nor expression.
     *
     * @return the Norified expression
     */
    @Override
    public Expression norify() {
        Expression e1 = new Nor(getLeft().norify(), getLeft().norify());
        Expression e2 = new Nor(getRight().norify(), getRight().norify());
        return new Nor(e1, e2);
    }
/*
    /**
     * Simplifies the And expression.
     *
     * @return the simplified expression
     */
    /*
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        try {
            // Evaluate if there are no variables
            Expression leftVal = new Val(simpleLeft.evaluate());
            Expression rightVal = new Val(simpleRight.evaluate());
            And e = new And(leftVal, rightVal);
            return new Val(e.evaluate());
        } catch (Exception ignored) {
        }

        try {
            // x & 1 = x
            if (simpleLeft.evaluate() == true) {
                return simpleLeft;
            }
        } catch (Exception ignored) {
        }

        try {
            // 1 & x = x
            if (simpleRight.evaluate() == true) {
                return simpleRight;
            }
        } catch (Exception ignored) {
        }

        try {
            // x & 0 = 0
            if (simpleLeft.evaluate() == false) {
                return new Val(false);
            }
        } catch (Exception ignored) {
        }

        try {
            // 0 & x = 0
            if (simpleRight.evaluate() == false) {
                return new Val(false);
            }
        } catch (Exception ignored) {
        }

        try {
            // x & x = x
            if (simpleLeft.toString().equals(simpleRight.toString())) {
                return simpleLeft;
            }
        } catch (Exception ignored) {
        }

        return new And(simpleLeft, simpleRight);
    }
*/

    /**
     * Simplifies the And expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x & 1 = x
        if (simpleRight.getVariables().isEmpty()) {
            try {
                if (simpleRight.evaluate()) {
                    return simpleLeft;
                }
                return new Val(false);
            } catch (Exception ignored) {
                // Ignoring the exception- it means that it's not a var.
            }
        }
        // 1 & x = x
        if (simpleLeft.getVariables().isEmpty()) {
            try {
                if (simpleLeft.evaluate()) {
                    return simpleRight;
                }
                return new Val(false);
            } catch (Exception ignored) {
            }
        }
        // x & x = x
        if (simpleLeft.toString().equals(simpleRight.toString())) {
            return simpleLeft;
        }
        // If no simplification rules apply, return the original And expression
        return new And(simpleLeft, simpleRight);
    }
}