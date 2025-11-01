// 211721477 Omri Nahum

import java.util.Map;

/**
 * Represents an XOR (Exclusive OR) logical expression of two sub-expressions.
 */
public class Xor extends BinaryExpression {

    /**
     * Constructs an XOR expression with given left and right sub-expressions.
     *
     * @param left  the left sub-expression
     * @param right the right sub-expression
     */
    public Xor(Expression left, Expression right) {
        super(left, right);
    }

    /**
     * Evaluates the XOR expression with variable assignments.
     *
     * @param assignment the assignment of variables
     * @return true if the XOR expression evaluates to true, false otherwise
     * @throws Exception if evaluation encounters an error (e.g., variable not found)
     */
    @Override
    public Boolean evaluate(Map<String, Boolean> assignment) throws Exception {
        boolean l = getLeft().evaluate(assignment);
        boolean r = getRight().evaluate(assignment);
        return (l && !r) || (!l && r);
    }

    /**
     * Evaluates the XOR expression assuming all variables are previously assigned.
     *
     * @return true if the XOR expression evaluates to true, false otherwise
     * @throws Exception if evaluation encounters an error (e.g., variable not assigned)
     */
    @Override
    public Boolean evaluate() throws Exception {
        boolean l = getLeft().evaluate();
        boolean r = getRight().evaluate();
        return (l && !r) || (!l && r);
    }

    /**
     * Returns a string representation of the XOR expression.
     *
     * @return a string representing the XOR expression in the form "(left ^ right)"
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " ^ " + getRight().toString() + ")";
    }

    /**
     * Creates a new instance of Xor with the given left and right expressions.
     *
     * @param left  the left sub-expression
     * @param right the right sub-expression
     * @return a new instance of Xor with the specified sub-expressions
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new Xor(left, right);
    }

    /**
     * Converts the XOR expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        // (left nand (left nand right)) nand (right nand (left nand right))
        Expression e1 = new Nand(getLeft().nandify(), new Nand(getLeft().nandify(), getRight().nandify()));
        Expression e2 = new Nand(getRight().nandify(), new Nand(getLeft().nandify(), getRight().nandify()));
        return new Nand(e1, e2);
    }

    /**
     * Converts the XOR expression to an equivalent Nor expression.
     *
     * @return the NORified expression
     */
    @Override
    public Expression norify() {
        // ((left nor left) nor (right nor right)) nor (left nor right)
        Expression e1 = new Nor(getLeft().norify(), getLeft().norify());
        Expression e2 = new Nor(getRight().norify(), getRight().norify());
        Expression e3 = new Nor(getLeft().norify(), getRight().norify());
        return new Nor(new Nor(e1, e2), e3);
    }

    /**
     * Simplifies the Xor expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x ^ 1 = ~x
        if (simpleRight.getVariables().isEmpty()) {
            try {
                if (simpleRight.evaluate()) {
                    return new Not(simpleLeft);
                }
                // x ^ 0 = x
                return simpleLeft;
            } catch (Exception ignored) {
                // Ignoring the exception- it means that it's not a var.
            }
        }
        // 1 ^ x = ~x
        if (simpleLeft.getVariables().isEmpty()) {
            try {
                if (simpleLeft.evaluate()) {
                    return new Not(simpleRight);
                }
                // 0 ^ x = x
                return simpleRight;
            } catch (Exception ignored) {
            }
        }
        // x ^ x = 0
        if (simpleLeft.toString().equals(simpleRight.toString())) {
            return new Val(false);
        }
        // If no simplification rules apply, return the original Xor expression
        return new Xor(simpleLeft, simpleRight);
    }
}

