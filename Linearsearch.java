package searching;
// import java.util.Scanner;

// public class Linearsearch {
//     public static void main(String[] args) {
    
//         Scanner input = new Scanner(System.in);

//         int[] arr2 = {2,1,334,1,34,201};

//         System.out.print("Enter a number : ");
//         int target2 = input.nextInt();

//         // int target2 = 201;

//         int answer = linearsearch(arr2, target2);
//         System.out.println(answer);
         
//     }
//     static int linearsearch(int[] arr,int target){

//         if (arr.length==0){
//             return -1;   //underflow
//         }

//         for (int i=0;i< arr.length;i++){
//             int element = arr[i];
//             if (element==target){
//                 return i;
//             }
//         }
//         return -1;  
//     }
// }






//staring and ending range 
import java.util.Scanner;

public class Linearsearch {
    public static void main(String[] args) {
    
        Scanner Input = new Scanner(System.in);

        int[] arr2 = {2,1,334,1,34,201,234,321,65,45,87,49,685};

        System.out.print("Enter a number : ");
        int target2 = Input.nextInt();

        // int target2 = 201;

        int answer = linearsearch(arr2, target2,0,10 );
        System.out.println(answer);
         
    }
    static int linearsearch(int[] arr,int target, int start,int end){

        if (arr.length==0){
            return -1;   //underflow
        }

        for (int i=start;i<=end;i++){
            int element = arr[i];
            if (element==target){
                return i;
            }
        }
        return -1;  
    }
}

