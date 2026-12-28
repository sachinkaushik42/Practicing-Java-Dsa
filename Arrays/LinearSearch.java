import java.util.*;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];

        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int target = 34;

        boolean isfound = false;
        for(int i=0; i<arr.length; i++) {
            if(arr[i] == target){
                System.out.println("Element exists in array.");
                isfound = true;
                break;
            }
        }
    if(!isfound) {
        System.out.println("Element doesn't exists in array.");
    }
        
        sc.close();
    }
}
