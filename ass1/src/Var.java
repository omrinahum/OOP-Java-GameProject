// 211721477 Omri Nahum

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The Var class represents a variable in a boolean expression.
 */
public class Var implements Expression {
    private final String name;

    /**
     * Constructs a Var object with the specified variable name.
     *
     * @param name the name of the variable
     */
    public Var(String name) {
        this.name = name;
    }

    /**
     * Evaluates the variable based on the given variable assignment.
     *
     * @param assignment the variable assignments
     * @return the boolean value of the variable from the assignment
     * @throws Exception if the variable is not found in the assignment
     */
    @Override
    public Boolean evaluate(Map<String, Boolean> assignment) throws Exception {
        if (!assignment.containsKey(name)) {
            throw new Exception("Variable not in assignment: " + name);
        }
        return assignment.get(name);
    }

    /**
     * Throws an exception because evaluating a variable requires an assignment.
     *
     * @return nothing
     * @throws Exception always thrown because assignment is required
     */
    @Override
    public Boolean evaluate() throws Exception {
        throw new Exception("Variable evaluation requires an assignment");
    }

    /**
     * Gets the list of variables in the expression, which is just this variable.
     *
     * @return a list containing the variable name
     */
    @Override
    public List<String> getVariables() {
        List<String> variables = new ArrayList<>();
        variables.add(name);
        return variables;
    }

    /**
     * Returns a string representation of the variable.
     *
     * @return the variable name as a string
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Assigns a new expression to the variable if the variable name matches.
     *
     * @param var        the variable name to assign
     * @param expression the expression to assign to the variable
     * @return the new expression if the variable name matches, otherwise this variable
     */
    @Override
    public Expression assign(String var, Expression expression) {
        if (name.equals(var)) {
            return expression;
        }
        return this;
    }

    /**
     * Converts the Var expression to an equivalent Nand expression.
     *
     * @return the Nandified expression
     */
    @Override
    public Expression nandify() {
        return this;
    }

    /**
     * Converts the Var expression to an equivalent Nor expression.
     *
     * @return the Norified expression
     */
    @Override
    public Expression norify() {
        return this;
    }

    /**
     * Simplifies the expression, which is just the variable itself since it cannot be simplified further.
     *
     * @return the simplified expression
     */
    @Override
    public Expression simplify() {
        return this;
    }
}

