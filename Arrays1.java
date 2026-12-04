import java.util.*;

public class Arrays1{
     //System.out.println("maths:" + marks[2]);
       /*  int marks[] = new int[50];
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        System.out.println("phy:" + marks[0]);
        System.out.println("chem:" + marks[1]);
        System.out.println("maths:" + marks[2]);
        marks[2] = marks[2] + 1;//update  the marks in index 2....
         System.out.println("maths:" + marks[2]);*/

         //Arrays pass as a arguments....
         
        /* public static void update(int marks[]){  //arrays as a argument
           for (int i=0; i<marks.length; i++){
              marks[i] = marks[i] +1;

           }
         }
          public static void main(String args[]){
            int marks[] = {98,99,97};//define the array
            update(marks); //call

          
         for (int i=0; i<marks.length; i++ ){
                System.out.print(marks[i] + " ");

        }
        System.out.println();
}*/  

// Find The Largest Number in Given Arrar.....
   /*public static void main(String args[]){
     int numbers[] = {1, 2, 6, 5};
     System.out.println("largest value is : " + getLargest(numbers));

   }
   public static int getLargest(int numbers[]){ //it return type..
    int largest = Integer.MIN_VALUE; //-infinite
    for(int i=0; i<numbers.length; i++){
        if(largest < numbers[i]){
            largest = numbers[i];
        }
    }
    return largest;


   }*/

  //Binary Search....
 
 /* public static int binarySearch(int numbers[], int key){  //Function 1.
    int start = 0;
    int end = numbers.length-1;
    while(start <=end){
        int mid = (start + end)/2; //mid index..2
        if(numbers[mid] ==key){ //middle
            return mid;
        
        }
        else if(numbers[mid] <key){//right..
            start = mid+1;

        }
        else{
            end = mid-1; //left...

        }
    }
            return -1;
        
        

    }
    public static void main(String args[]){ //Main 3.
        int numbers[] = {2, 4, 6, 8, 12, 14}; //define the array
        int key= 10;
        System.out .println("Index for the key:" + binarySearch(numbers, key));

    }*/

    //Reverse the Array...
//{Swapping Tecnique}

   /* public static void reverse(int numbers[]){
        int first = 0;
        int last = numbers.length -1;
        while(first < last){
            //line of code of swapping...fix
            int temp  = numbers[last];
            numbers[first] = numbers[last];
            numbers[first] = temp;
            first++;
            last--;
            
        }
    }
    public static void main(String args[]){
        int numbers[] = {2, 4, 6, 8, 12};
        reverse(numbers);
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }*/

   /* public static void printPair(int numbers[]){
        int tp = 0;
        for(int i=0; i<numbers.length; i++){
            int curr = numbers[i]; //2, 4, ,6, 8, 10
            for( int j=i+1; j<numbers.length; j++){
                System.out.print("(" + curr + "," + numbers[j] + ")");
                tp++;
            }
                System.out.println();

            
        }
        System.out.println("Total Pairs:" + tp);

    }
    public static void main(String args[]){
        int numbers[] = {2, 4, 6, 8, 10};//define
        printPair(numbers);//call
    }*/

    //total pairs...n(n-1)/2


    //Print Subarrays...


   /*  public static void printSubarrays(int numbers[]){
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
    }*/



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

    

    



