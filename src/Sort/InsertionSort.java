package Sort;

import java.util.Arrays;

public class InsertionSort {
	
	
	
	/* 
	 * Practice with Insertion sort and JAVA'S built in functions.
	 * Demonstrates sorting arrays of Strings,
	 * arrays of integers in both ascending and descending order
	 * Multiple methods included for self practice and study
	 */
	
	
	static String [] names = {"Allison", "Joe", "Billy", "Joel"};
	static String [] places = {"Paris", "New York", "Seoul", "Tokyo"};
	static int [] numbers = {2, 3, 5, 6, 8};
	
	public static void main(String[]args) {
		/*non static 
		InsertionSort sorter  = new InsertionSort();
		sorter.insertionSortPlaces();
		sorter.insertionSortNames();
		sorter.insertionSortNumbers();
		
		System.out.println(Arrays.toString(sorter.names));
		System.out.println(Arrays.toString(sorter.places));
		System.out.println(Arrays.toString(sorter.numbers));
		*/
		
		//static
		/*
		Arrays.sort(places);
		Arrays.sort(numbers);
		Arrays.sort(names);
		System.out.println(Arrays.toString(places));
		System.out.println(Arrays.toString(numbers));
		System.out.println(Arrays.toString(names));
		*/
		
		
		insertionSort(names);
		insertionSort(places);
		
		//sorts numbers in ascending order
		insertionSortNumbersASC(numbers);
		//prints numbers
		System.out.println(Arrays.toString(numbers));//print now as the next print statement will overwrite this
		
		//sorts numbers in descending order
		insertionSortNumbersDEC(numbers);
		//prints numbers
		System.out.println(Arrays.toString(numbers));
		
		//prints places
		System.out.println(Arrays.toString(places));
		
		//prints names
		System.out.println(Arrays.toString(names));
		
	}
	
	
	public static void insertionSort(String [] arr) {
		for(int i = 1; i < arr.length;i++) {
			String key = arr[i];
			int j = i -1;
			
			while(j >= 0 && arr[j].compareToIgnoreCase(key) > 0) {
				arr[j + 1] = arr[j];
				j--;
			}
			
			arr[j+1] = key;
			
		}
	}
	
	public static void insertionSortNumbersASC(int [] arr) {
		for(int i = 1; i < arr.length; i++) {
			int key = arr[i];
			int j = i - 1;
			
		while(j >= 0 && arr[j] > key) {
			arr[j + 1] = arr[j];
			j--;
		}
			arr[j + 1] = key;
		}
	}
	
	public static void insertionSortNumbersDEC(int[] arr) {
		for(int i = 1; i < arr.length; i++) {
			int key = arr[i];
			int j = i - 1;
			
			while(j >= 0 && arr[j] < key) {
				arr[j +1] = arr[j];
				j--;
			}
			
			arr[j + 1] = key;
			
		}
	}
	
	
	/*
	public static void insertionSortNames() {
	for(int i = 1; i < names.length; i++) {
		String key = names[i];
		int j = i - 1;
		while(j >=  0 && names[j].compareToIgnoreCase(key) > 0) {
			names[j +1] = names[j];
			j--;
		}
		names[j + 1] = key;
		
		}
	
	}
	
	*/
	
	/*
	public static void insertionSortPlaces() {
		for(int i = 1; i < places.length; i++) {
			String key = places[i];
			int j = i -1;
			while(j >=0 && places[j].compareToIgnoreCase(key) > 0){
				places[j + 1] = places[j];
				j--;
			}
			places[j + 1] = key;
		}
	}
	*/
	
	/*
	public static void insertionSortNumbers() {
		for(int i = 1; i < numbers.length; i++) {
			int key = numbers[i];
			int j = i -1;
		while(j >= 0 && numbers[j] > key) {
			numbers[j +1] = numbers[j];
			j--;
		}
		numbers[j + 1] = key;
		}
	}
	
	*/
	
}
