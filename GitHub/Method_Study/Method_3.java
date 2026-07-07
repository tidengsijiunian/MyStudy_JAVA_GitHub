package Method_Study;

public class Method_3 {
    public static void main(String[] args) {
//        定义一个方法遍历数组遍历格式如下:
//        [1, 2, 3, 4, 5]
        int arr [] ={1,2,3,4,5};
        PrintArray(arr);
        int arr2 [] = {9,8,7,6,5,4,3,2,1};
        PrintArray(arr2);

    }
    public static void PrintArray(int array []){
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1){
                System.out.print(array[i]);
            }else {
                System.out.print(array[i] + ", ");
            }
        }
        System.out.println("]");
        return;
    }
}
