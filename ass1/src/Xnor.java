// 211721477 Omri Nahum

import java.util.Map;

/**
 * Represents an XNOR (Exclusive NOR) logical expression of two sub-expressions.
 */
public class Xnor extends BinaryExpression {

    /**
     * Constructs an XNOR expression with given left and right sub-expressions.
     *
     * @param left  the left sub-expression
     * @param right the right sub-expression
     */
    public Xnor(Expression left, Expression right) {
        super(left, right);
    }

    /**
     * Evaluates the XNOR expression with variable assignments.
     *
     * @param assignment the assignment of variables
     * @return true if the XNOR expression evaluates to true, false otherwise
     * @throws Exception if evaluation encounters an error (e.g., variable not found)
     */
    @Override
    public Boolean evaluate(Map<String, Boolean> assignment) throws Exception {
        boolean l = getLeft().evaluate(assignment);
        boolean r = getRight().evaluate(assignment);
        return (l && r) || (!l && !r);
    }

    /**
     * Evaluates the XNOR expression assuming all variables are previously assigned.
     *
     * @return true if the XNOR expression evaluates to true, false otherwise
     * @throws Exception if evaluation encounters an error (e.g., variable not assigned)
     */
    @Override
    public Boolean evaluate() throws Exception {
        boolean l = getLeft().evaluate();
        boolean r = getRight().evaluate();
        return (l && r) || (!l && !r);
    }

    /**
     * Returns a string representation of the XNOR expression.
     *
     * @return a string representing the XNOR expression in the form "(left # right)"
     */
    @Override
    public String toString() {
        return "(" + getLeft().toString() + " # " + getRight().toString() + ")";
    }

    /**
     * Creates a new instance of Xnor with the given left and right expressions.
     *
     * @param left  the left sub-expression
     * @param right the right sub-expression
     * @return a new instance of Xnor with the specified sub-expressions
     */
    @Override
    protected Expression createInstance(Expression left, Expression right) {
        return new Xnor(left, right);
    }

    /**
     * Converts the XNOR expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        // (left nand left) nand ((right nand right) nand (left nand right))
        Expression e1 = new Nand(new Nand(getLeft().nandify(), getLeft().nandify()),
                new Nand(getRight().nandify(), getRight().nandify()));
        Expression e2 = new Nand(getLeft().nandify(), getRight().nandify());
        return new Nand(e1, e2);
    }

    /**
     * Converts the XNOR expression to an equivalent Nor expression.
     *
     * @return the NORified expression
     */
    @Override
    public Expression norify() {
        // (left nor right) nor (left nor (left nor right))
        Expression e1 = new Nor(getLeft().norify(), getRight().norify());
        Expression e2 = new Nor(getLeft().norify(), e1);
        Expression e3 = new Nor(getRight().norify(), e1);
        return new Nor(e2, e3);
    }

    /**
     * Simplifies the Xnor expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleLeft = getLeft().simplify();
        Expression simpleRight = getRight().simplify();

        // x # x = true
        if (!simpleRight.getVariables().isEmpty() && !simpleLeft.getVariables().isEmpty()) {
            if (simpleRight.toString().equals(simpleLeft.toString())) {
                return new Val(true);
            }
        }
        // If no simplification rules apply, return the original Xnor expression
        return new Xnor(simpleLeft, simpleRight);
    }
}


