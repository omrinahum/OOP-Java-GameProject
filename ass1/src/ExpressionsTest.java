// 211721477 Omri Nahum

import java.util.HashMap;

/**
 * The ExpressionsTest class demonstrates the usage of logical expressions
 * including evaluate, nandify, norify, and simplify.
 */
public class ExpressionsTest {

    /**
     * The main method demonstrating the creation and manipulation of logical expressions.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If an error occurs during evaluation.
     */
    public static void main(String[] args) throws Exception {
        Expression x = new Var("x");
        Expression y = new Var("y");
        Expression z = new Var("z");
        Expression ex = new Xnor(new Xor(x, new Val(true)),
                new Not(new And(new Or(x, y),
                        new Xor(new Val(false), z))));

        // Print the string representation of the expression
        System.out.println(ex.toString());

        // Create a map with variable assignments
        HashMap<String, Boolean> map = new HashMap<>();
        map.put("x", true);
        map.put("y", false);
        map.put("z", false);

        try {
            // Evaluate the expression with the given variable assignments
            System.out.println(ex.evaluate(map));
        } catch (Exception ignored) {
        }

        // Print the nandified version of the expression
        System.out.println(ex.nandify().toString());

        // Print the norified version of the expression
        System.out.println(ex.norify().toString());

        // Print the simplified version of the expression
        System.out.println(ex.simplify().toString());
    }
}
