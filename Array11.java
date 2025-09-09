package arrays;

import java.util.Arrays;

public class Array11 {
	
	public static void duplicate(int[] arr)
	{
		
		for(int i = 0; i<arr.length;i++)
		{
			int x = Math.abs(arr[i]);
			
			if(arr[x]>0)
			{
				arr[x] = -arr[x];
			}
			else
			{
			    System.out.println("Duplicate value is :" + x);	
				
			}
		}
		
	}

	public static void main(String[] args) {
		
		System.out.println("Program for Finding all Duplicate Element in Array, Where Array size is N but Element lies between    0 to N-1\n ");
		
		
		int[] arr = {1,5,4,7,3,4,3,2,5,6};
		
		duplicate(arr);
	
	}

}
