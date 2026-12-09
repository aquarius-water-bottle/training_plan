public class lec10_2 {
    public static void main(String[] args) {
        int arr[] = {154, 25, 63, 34, 564, 23, 12, 45, 67, 89};
        int max = arr[0];
        int min = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}
