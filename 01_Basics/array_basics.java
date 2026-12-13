public class array_basics {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
    
    //3. Reverse an Array
        // for(int i = arr.length-1 ;i >= 0;i--){
        //     System.out.println(arr[i]);
        // }

    //4. Reverse an Array using Two pointer technique
    int left = 0;
    int right = arr.length-1;
    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;

    }
    for(int j = 0;j < arr.length;j++){
        System.out.println(arr[j]);
    }
    }
    

    
}
