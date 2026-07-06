package searching;
public class minlinearsearch {
    public static void main(String[] args) {
        
        int[] Array = {12,23,34,45,56,6,7,78,89,90,1};

        int answer = minimum(Array);
        System.out.println(answer);
    }

    static int minimum(int[] arr){
        int ans = arr[0];
        for (int min =1;min<arr.length;min++){
            if(arr[min]<ans){
                ans=arr[min];
            }
        }
return ans;
    }
}
