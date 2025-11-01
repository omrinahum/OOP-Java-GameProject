// 211721477 Omri Nahum

import java.util.List;
import java.util.Map;

/**
 * The Val class represents a boolean constant value in an expression.
 */
public class Val implements Expression {
    private final Boolean value;

    /**
     * Constructs a Val object with the specified boolean value.
     *
     * @param value the boolean value
     */
    public Val(Boolean value) {
        this.value = value;
    }

    /**
     * Evaluates the expression using the provided variable assignment.
     * Since Val represents a constant value, the assignment is not used.
     *
     * @param assignment the variable assignment
     * @return the boolean value of this Val
     */
    @Override
    public Boolean evaluate(Map<String, Boolean> assignment) {
        return value;
    }

    /**
     * Evaluates the expression with no variable assignment.
     *
     * @return the boolean value of this Val
     */
    @Override
    public Boolean evaluate() {
        return value;
    }

    /**
     * Returns an empty list since Val contains no variables.
     *
     * @return an empty list of variable names
     */
    @Override
    public List<String> getVariables() {
        return List.of();
    }

    /**
     * Returns a string representation of the Val object.
     *
     * @return "T" for true and "F" for false
     */
    @Override
    public String toString() {
        if (this.value) {
            return "T";
        }
        return "F";
    }

    /**
     * Assigns a new expression to a variable. Since Val is a constant, it returns itself.
     *
     * @param var        the variable name
     * @param expression the expression to assign
     * @return this Val object
     */
    @Override
    public Expression assign(String var, Expression expression) {
        return this;
    }

    /**
     * Converts the expression to an equivalent Nand expression.
     * Since Val is a constant, it returns itself.
     *
     * @return this Val object
     */
    @Override
    public Expression nandify() {
        return this;
    }

    /**
     * Converts the expression to an equivalent Nor expression.
     * Since Val is a constant, it returns itself.
     *
     * @return this Val object
     */
    @Override
    public Expression norify() {
        return this;
    }

    /**
     * Simplifies the expression.
     * Since Val is already a constant, it returns itself.
     *
     * @return this Val object
     */
    @Override
    public Expression simplify() {
        return this;
    }
}

