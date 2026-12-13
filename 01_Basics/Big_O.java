public class Big_O {
    public static void main(String[] args) {
    int[] arr = {12, 45, 7, 89, 23, 56};

    //1. print Array element
    for(int i=0;i < arr.length;i++){
        System.out.println(arr[i]);
    }
    //2. find largest and smallest element in the Array
    int largest = arr[0];
    int smallest = arr[0];
    for(int j = 1 ;j < arr.length;j++){
        if(largest<arr[j]){
            largest = arr[j];
        }   
        if(smallest>arr[j]){
            smallest = arr[j];
        }
    }
    System.out.println("Largest: "+largest);
    
    System.out.println("Smallest: "+smallest);
}

}