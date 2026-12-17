package Week3;

public class TwoD_Array {
    public static void main(String[] args) {
        char[][] arr ={{'a','b'},{'c','d'}};
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr.length;j++){
                System.out.println(arr[i][j]);
            }
        }
    }
}
