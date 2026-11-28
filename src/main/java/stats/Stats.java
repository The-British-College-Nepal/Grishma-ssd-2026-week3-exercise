package stats;

import java.util.Arrays;

// TODO [Step 1.1]: Fix the messy indentation and formatting of this class!
// TODO [Step 3.1]: Add class-level Javadoc with @author tag
public class Stats {

    // TODO [Step 1.2]: Encapsulate fields! Add the 'private' modifier to both attributes
   private int[] numbers;
    private int count;

    // TODO [Step 3.2]: Add Javadoc with @param capacity
	/**
	 * Creates a Stats object with the specified array capacity.
	 *
	 * @param capacity the maximum number of values the array can store
	 */
    public Stats(int capacity) {
        numbers = new int[capacity];
    }

    // TODO [Step 3.3]: Add Javadoc with @param value
	/**
	 * Adds a value to the statistics array.
	 *
	 * @param value the integer value to be added
	 */
    public void addValue(int value) {
        numbers[count] = value;
        count++;
    }

    // TODO [Step 1.3]: Fix the bug! This should return 'count', not 'numbers.length'
    // TODO [Step 3.4]: Add Javadoc with @return

	/**
	 * Returns the number of values currently added to the array.
	 *
	 * @return the actual number of values added
	 */
	public int getCount() {
		return this.count;
	}

    // TODO [Step 1.4]: Ensure this method is named getMax() (not getA)
    // TODO [Step 2.1]: Iterate through 1 to count (NOT numbers.length) to find highest value
    // TODO [Step 3.5]: Throw IllegalStateException if count == 0 ("No values have been added")
	/**
	 * Returns the highest value added to the statistics array.
	 *
	 * @return the maximum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		int max = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		return max;
	}

    // TODO [Step 1.5]: Ensure this method is named getMin() (not getB)
    // TODO [Step 2.2]: Iterate through 1 to count (NOT numbers.length) to find lowest value
    // TODO [Step 3.6]: Throw IllegalStateException if count == 0 ("No values have been added")
	/**
	 * Returns the lowest value added to the statistics array.
	 *
	 * @return the minimum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		int min = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}

		return min;
	}
    // TODO [Step 2.3]: Sum all added values (loop up to count, NOT numbers.length)
    // TODO [Step 3.7]: Add Javadoc with @return
	/**
	 * Calculates the sum of all values added to the statistics array.
	 *
	 * @return the total sum of all added values
	 */
	public int getTotal() {
		int total = 0;

		for (int i = 0; i < count; i++) {
			total += numbers[i];
		}

		return total;
	}

    // TODO [Step 1.6]: Ensure this method is named getAverage() (not get)
    // TODO [Step 2.4]: Divide total by count (NOT numbers.length) as a double
    // TODO [Step 3.8]: Throw IllegalStateException if count == 0 ("No values have been added")
	/**
	 * Calculates the average of all values added to the statistics array.
	 *
	 * @return the average of all added values
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		return (double) getTotal() / count;
	}

    @Override
    public String toString() {
        return Arrays.toString(numbers);
    }
}
