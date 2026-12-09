package week03_methods_arrays_strings.day11;

public class Declaration01 {

    /*
     * Access modifiers in Java
     *
     * public      -> Any class can access
     * protected   -> Same package and subclasses
     * (none)      -> Same package only (called package-private)
     * private     -> The class itself only
     */

    private double balance = 0;

    public void deposit(double value) { // Anyone can call it
        validate(value);
        balance += value;
    }

    private void validate(double value) { //only the class call
        if (value <= 0) throw new IllegalArgumentException("Invalid value");
    }

    /*
     * Other modifiers in Java
     *
     * static    -> The method belongs to the class, not to an object.
     *              Called with Class.method() and cannot access instance attributes.
     * final     -> The method cannot be overridden in subclasses.
     * abstract  -> The method is declared without a body, and subclasses
     *              are required to implement it.
     */
}
