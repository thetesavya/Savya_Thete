package com.Savya;

public class q6_test {
	public static void mian()
	{
		int[] arr = {64, 25, 12, 22, 11};
		int len = arr.length;
		int counter=0;
		
		for(int i=0; i<len; i++) {
            System.out.print(arr[i]+" ");
		}

		for(int i=len-1; i>0; --i) {
            int swapped = 0;
            for(int j=0; j<i; j++) {
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    counter++;
                }
                for(int k=0; k<len; k++) {
                    System.out.print(arr[k]+" ");
            }
        }
	  }
		System.out.println("Total swaps: "+counter);
		for(int k=0; k<len; k++) {
            System.out.print(arr[k]+" ");
	}
}
