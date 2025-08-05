package sysImplementation;

import java.util.ArrayList;

public class Utilities {

	public static String addDelimiter(String str, char delimiter) {
		if (str.length() == 1) {
			return str.substring(0, 1);
		}
		return str.charAt(0) + Character.toString(delimiter) + addDelimiter(str.substring(1), delimiter);
	}

	public static String getDigits(String str) {
		if (str.isEmpty()) {
			return "";
		}
		if (Character.isDigit(str.charAt(0))) {
			return str.charAt(0) + getDigits(str.substring(1));
		} else {
			return getDigits(str.substring(1));
		}
	}

	public static void replaceCharacter(char[] array, char target, char replacement) {
		if (array.length == 0) {
			return;
		}
		replaceCharacterHelper(array, target, replacement, 0);
	}

	private static void replaceCharacterHelper(char[] array, char target, char replacement, int index) {
		if (index >= array.length) {
			return;
		}
		if (array[index] == target) {
			array[index] = replacement;
		}
		replaceCharacterHelper(array, target, replacement, index + 1);
	}

	public static int getSumEven(int[] array) {
		return getSumEven(array, 0);
	}

	private static int getSumEven(int[] array, int index) {
		if (index >= array.length) {
			return 0;
		}
		if (array[index] % 2 == 0) {
			return array[index] + getSumEven(array, index + 1);
		} else {
			return getSumEven(array, index + 1);
		}
	}

	public static ArrayList<Integer> getListRowIndices(int[][] array, int rowLength) {
		return getListRowIndices(array, rowLength, 0, new ArrayList<>());
	}

	private static ArrayList<Integer> getListRowIndices(int[][] array, int rowLength, int index,
			ArrayList<Integer> result) {
		if (index >= array.length) {
			return result;
		}
		if (array[index].length == rowLength) {
			result.add(index);
		}
		return getListRowIndices(array, rowLength, index + 1, result);
	}

	public static int replaceCells(char[][] array, int x, int y, char target, char replacement) {
		if (!isValid(array, x, y, target)) {
			return 0;
		}
		return replaceCellsHelper(array, x, y, target, replacement);
	}

	private static int replaceCellsHelper(char[][] array, int x, int y, char target, char replacement) {
		if (!isValid(array, x, y, target)) {
			return 0;
		}
		int total = 1;
		array[x][y] = replacement;

		// Check all adjacent cells
		total += replaceCellsHelper(array, x - 1, y - 1, target, replacement);
		total += replaceCellsHelper(array, x, y - 1, target, replacement);
		total += replaceCellsHelper(array, x + 1, y - 1, target, replacement);
		total += replaceCellsHelper(array, x - 1, y, target, replacement);
		total += replaceCellsHelper(array, x + 1, y, target, replacement);
		total += replaceCellsHelper(array, x - 1, y + 1, target, replacement);
		total += replaceCellsHelper(array, x, y + 1, target, replacement);
		total += replaceCellsHelper(array, x + 1, y + 1, target, replacement);

		return total;
	}

	private static boolean isValid(char[][] array, int x, int y, char target) {
		return x >= 0 && y >= 0 && x < array.length && y < array[0].length && array[x][y] == target;
	}
}
