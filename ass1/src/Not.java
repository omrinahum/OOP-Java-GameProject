// 211721477 Omri Nahum

import java.util.Map;

/**
 * The Not class represents a logical NOT operation in a unary expression.
 */
public class Not extends UnaryExpression {

    /**
     * Constructs a Not object with the specified expression.
     *
     * @param exp the expression
     */
    public Not(Expression exp) {
        super(exp);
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
        return !getExp().evaluate(assignment);
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the result of the evaluation
     * @throws Exception if the expression contains an unassigned variable
     */
    @Override
    public Boolean evaluate() throws Exception {
        return !getExp().evaluate();
    }

    /**
     * Returns a string representation of the Not expression.
     *
     * @return a string representation of the Not expression
     */
    @Override
    public String toString() {
        return "~(" + getExp().toString() + ")";
    }

    /**
     * Creates a new instance of the Not expression with the specified operand.
     *
     * @param operand the operand expression
     * @return a new Not expression instance
     */
    @Override
    protected Expression createInstance(Expression operand) {
        return new Not(operand);
    }

    /**
     * Converts the Not expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        return new Nand(this.getExp().nandify(), this.getExp().nandify());
    }

    /**
     * Converts the Not expression to an equivalent Nor expression.
     *
     * @return the Norified expression
     */
    @Override
    public Expression norify() {
        return new Nor(this.getExp().norify(), this.getExp().norify());
    }

    /**
     * Simplifies the Not expression.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        Expression simpleE = getExp().simplify();
        return new Not(simpleE);
    }
}


