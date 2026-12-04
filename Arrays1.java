
import java.util.Arrays;

public class Arrays1 {

    // 1. Update Array Elements
    public static void update(int marks[]) {
        for (int i = 0; i < marks.length; i++) {
            marks[i] = marks[i] + 1;
        }
    }

    // 2. Find the Largest Element in an Array
    public static int getLargest(int numbers[]) {
        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }

    // 3. Binary Search (Array must be sorted)
    public static int binarySearch(int numbers[], int key) {
        int start = 0;
        int end = numbers.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (numbers[mid] == key) {
                return mid;
            } 
            else if (numbers[mid] < key) {
                start = mid + 1;
            } 
            else {
                end = mid - 1;
            }
        }

        return -1;
    }

    // 4. Reverse an Array Using Swapping
    public static void reverse(int numbers[]) {
        int first = 0;
        int last = numbers.length - 1;

        while (first < last) {
            int temp = numbers[first];
            numbers[first] = numbers[last];
            numbers[last] = temp;

            first++;
            last--;
        }
    }

    // 5. Print All Pairs of an Array
    public static void printPairs(int numbers[]) {
        int totalPairs = 0;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                System.out.print("(" + numbers[i] + ", " + numbers[j] + ") ");
                totalPairs++;
            }
            System.out.println();
        }

        System.out.println("Total Pairs: " + totalPairs);
    }

    // Main Method
    public static void main(String args[]) {

        // Example 1: Update Array
        int marks[] = {98, 99, 97};
        update(marks);
        System.out.println("Updated Marks: " + Arrays.toString(marks));

        // Example 2: Find Largest Element
        int numbers[] = {1, 2, 6, 5};
        System.out.println("Largest Element: " + getLargest(numbers));

        // Example 3: Binary Search
        int sortedNumbers[] = {2, 4, 6, 8, 12, 14};
        int key = 10;
        System.out.println("Index of Key: " + binarySearch(sortedNumbers, key));

        // Example 4: Reverse Array
        int reverseNumbers[] = {2, 4, 6, 8, 12};
        reverse(reverseNumbers);
        System.out.println("Reversed Array: " + Arrays.toString(reverseNumbers));

        // Example 5: Print All Pairs
        int pairNumbers[] = {2, 4, 6, 8, 10};
        System.out.println("All Pairs:");
        printPairs(pairNumbers);
    }
}


    //total pairs...n(n-1)/2


    //6.Print Subarrays...


    public static void printSubarrays(int numbers[]){
        for (int i=0; i<numbers.length; i++){
            //int start = i;
            for(int j=i; j<numbers.length; j++){
               // int end = j;
                for(int k=i; k<=j; k++){  //print...
                    System.out.print(numbers[k] + " "); //Subarray...
                }
                System.out.println();

            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int numbers[] = {2,4,6,8,10};//define
        printSubarrays(numbers);//call
    }



     public static void printSubarrays(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i=0; i<numbers.length; i++){
            //int start = i;
            for(int j=i; j<numbers.length; j++){
               // int end = j;
                for(int k=i; k<=j; k++){  //print...
                    currSum += numbers[k];
                    System.out.print(numbers[k] + " "); //Subarray...
                    
                    
                }
                System.out.println();
                
                }

            }
             System.out.println(currSum);
                if(maxSum < currSum){
                    maxSum = currSum;
        }
        System.out.println("max sum = " + maxSum);
    }
    

    public static void main(String args[]){
        int numbers[] = {2,4,6,8,10};//define
        printSubarrays(numbers);//call
    }
  }

    

    



