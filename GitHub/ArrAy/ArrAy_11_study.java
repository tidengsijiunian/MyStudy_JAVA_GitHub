package ArrAy;

public class ArrAy_11_study {
    public static void main(String[] args) {
//        作业2:合并有序数组(力扣算法)
//        给你两个有序数组arr1和arr2将两个数组中的数据合并到一个大数组中。
//        要求:合并之后的大数组也是有序的
//        举例1:
//        arr1:13579
//        arr2:246810
//        arr3:12345678910
        int arr1[] ={1, 3, 5, 7, 9};
        int arr2[] ={2, 4, 6, 8, 10};
        int arr3[] =new int[10];
        int i = 0,j = 0,k = 0;
        while (i < arr1.length && j < arr2.length){
            if (arr1[i] <= arr2[j]){
                arr3[k] = arr1[i];
                i++;
            }else {
                arr3[k] = arr2[j];
                j++;
            }
            k++;
        }
        while (i < arr1.length) {
            arr3[k] = arr1[i];
            i++;
            k++;
        }

        while (j < arr2.length) {
            arr3[k] = arr2[j];
            j++;
            k++;
        }
        for (int n = 0; n < arr3.length; n++) {
            System.out.println(arr3[n]);
        }
    }
}
