package BubbleSorting;


public class AscendingSort {

	public static void main(String[] args) {
		
		int arr[] = {36, 19, 29, 12, 5};
		
		for(int i = 0; i < arr.length; i++) { // no of rounds
			
			for(int j = 0; j < arr.length-1; j++) {
				if(arr[j] > arr[j + 1]) {  // 1st element > 2nd element
					
					int temp = arr[j];
					arr[j] = arr[j+1];   // swaping 
					arr[j + 1] = temp;
				}
			}
		}
		
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		
	}

}
