package stats;

import java.util.Arrays;

/**
 * Calculates statistical metrics from a dynamic collection of integer values.
 *
 * @author Grishma Adhikari
 */
public class Stats {


   private int[] numbers;
    private int count;


	/**
	 * Creates a Stats object with the specified array capacity.
	 *
	 * @param capacity the maximum number of values the array can store
	 */
    public Stats(int capacity) {
        numbers = new int[capacity];
    }


	/**
	 * Adds a value to the statistics array.
	 *
	 * @param value the integer value to be added
	 */
	public void addValue(int value) {
		if (count >= numbers.length) {
			throw new IllegalStateException("Array is full");
		}

		numbers[count] = value;
		count++;
	}


	/**
	 * Returns the number of values currently added to the array.
	 *
	 * @return the actual number of values added
	 */
	public int getCount() {
		return this.count;
	}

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
