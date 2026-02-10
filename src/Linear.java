public class Linear {
    static void main(String[] args) {
        int [] arr = {5,2,4,9,10,-19};
        int x = 1;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] ==x){
                System.out.println("Tim thay vi tri" +i);
                break;
            }else{
                System.out.println("khong tim thay");
                break;
            }
        }
    }
}
