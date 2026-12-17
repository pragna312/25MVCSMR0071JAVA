package Week3;

public class EvenArray {
    public static void main(String[] args) {
        /*for(int i=1;i<arr.length;i=i+2){
            System.out.println(arr[i]);
        }*/
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        for (int j : arr) {
            if (j % 2 == 0) {
                System.out.println(j);
            }
        }
    }
}
