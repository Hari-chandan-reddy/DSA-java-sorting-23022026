package com.sort;

import java.util.Arrays;

public class SelectionSort {
	
	public static void selection(int[] arr) {
		
		for(int index1 = 0; index1 < arr.length - 1; index1++) {
			int minElementIndex = index1;
			for(int index2 = index1 + 1; index2 < arr.length; index2++) {
				if(arr[index2] < arr[minElementIndex]) {
					minElementIndex = index2;
				}
			}
			int temp = arr[index1];
			arr[index1] = arr[minElementIndex];
			arr[minElementIndex] = temp;
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {10,20,15,30,25,9};
		
		SelectionSort.selection(arr);
		
		System.out.println(Arrays.toString(arr));
	}
}