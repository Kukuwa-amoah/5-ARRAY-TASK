import java.util.Arrays;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args){
        int[] num = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};
        System.out.println(Arrays.toString(num));


        System.out.println("Enter a number from the array given: " );
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();

        for (int i = 0; i < num.length; i++){
            if (num[i] == input){
                System.out.println("The index of the number you chose is " +  i);
            }
        }

        System.out.println("Enter the index from the array you wish to switch: " );
        System.out.println("Enter the first index: ");
        int index1 = scanner.nextInt();
        System.out.println("Enter the second index: ");
        int index2 = scanner.nextInt();

        //Using a temporary variable
        int temporary = num[index1];
        num[index1] = num[index2];
        num[index2] = temporary;
        System.out.println(" Your new array is: " + Arrays.toString(num));


        //Sorting the array in ascending order

        for (int i = 0; i < num.length - 1; i++) {
            int smallIndex = i;
            for (int j = i + 1; j < num.length; j++) {
                if (num[j] < num[smallIndex]) {
                    smallIndex = j;
                }
            }
            // swap numbers
                    int temp = num[i];
                    num[i] = num[smallIndex];
                    num[smallIndex] = temp;
        }


            System.out.print("In ascending order will be : " + Arrays.toString(num));


        //in descending order - same thing backwards

        for (int i = 0; i < num.length - 1; i++) {
            int bigIndex = i;
            for (int j = i + 1; j < num.length; j++) {
                if (num[j] > num[bigIndex]) {
                    bigIndex = j;
                }
            }

            int temp = num[i];
            num[i] = num[bigIndex];
            num[bigIndex] = temp;
        }


            System.out.println("In descending order will be : " + Arrays.toString(num) );

        //LINEAR SEARCH

        System.out.println("Enter a number from the descending order array for the search: ");
        int search = scanner.nextInt();

        int searchFound = -1;
        for (int i = 0; i < num.length; i++){
            if (num[i] == search){
                searchFound = i;
                break;
            }
        }

        if (searchFound !=-1){
            System.out.println("The number " + search + " is at index " + searchFound);

        }else{
            System.out.println( search + " not in the array");
        }

        //Binary Search
        System.out.println("Please enter a number for the binary search:");
        int targeted = scanner.nextInt();

        int leftIndex = 0;
        int rightIndex = num.length - 1;
        int foundBinary = -1;
        while (leftIndex <= rightIndex){
            int middle = (leftIndex + rightIndex) / 2;
            if (num[middle] == targeted){
                foundBinary = middle;
                break;
            }else if (num[middle] < targeted){
                leftIndex = middle + 1;
            }else{
                rightIndex = middle - 1;
            }
        }
        if (foundBinary != -1){
            System.out.println("The number " + targeted + " is at index " + foundBinary);

        }else{
            System.out.println( targeted + " not in the array");
        }
    }
}