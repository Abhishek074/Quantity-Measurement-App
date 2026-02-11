public class QuantityMeasurementApp {

    /**
     * Immutable value object representing a feet measurement.
     */
    public static final class Feet {
        private final double value; // measurement in feet

        /**
         * Creates a Feet measurement.
         * @param value measurement value in feet (UC1: no validation required)
         */
        public Feet(double value) {
            this.value = value;
        }

        /**
         * @return the raw value in feet.
         */
        public double getValue() {
            return value;
        }

        /**
         * Two Feet are equal if their numeric values are exactly equal
         * (per Double.compare).
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;                 // same reference
            if (obj == null || getClass() != obj.getClass()) return false; // null or different type
            Feet other = (Feet) obj;                      // safe cast
            return Double.compare(this.value, other.value) == 0; // numeric comparison
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }

        @Override
        public String toString() {
            return value + " ft";
        }
    }

    public static void main(String[] args) {
        // Step 6: Instantiate and compare
        Feet f1 = new Feet(3.0);
        Feet f2 = new Feet(3.00);
        Feet f3 = new Feet(4.5);

        System.out.println("f1: " + f1 + ", f2: " + f2 + ", f3: " + f3);
        System.out.println("f1 equals f2? " + f1.equals(f2)); // expected: true
        System.out.println("f1 equals f3? " + f1.equals(f3)); // expected: false
        System.out.println("f1 equals null? " + f1.equals(null)); // expected: false
        System.out.println("f1 equals string? " + f1.equals("3.0")); // expected: false
    }
}