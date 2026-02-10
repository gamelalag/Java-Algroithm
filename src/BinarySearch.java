public class BinarySearch {
    static int search(int[]arr,int n,int x){
        for(int i = 0;i<n;i++){
            if(arr[i] ==x){
                return i;
            }
        }
        return -1;
    }

    static void main(String[] args) {
        int[] a = {3,2,7,5,7,10,3};
        int n = a.length;
        int x = 7;
        int result = search(a,n,x);
        if(result == -1){
            System.out.println("Element is not present in array");
        }else{
            System.out.println("Element is present at index " + result + " in array");
        }
    }

}
