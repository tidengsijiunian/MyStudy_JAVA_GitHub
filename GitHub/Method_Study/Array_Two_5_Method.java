package Method_Study;

public class Array_Two_5_Method {
    public static void main(String[] args) {
        // 给定一个二维数组，计算每一行的和，并存入一个新的一维数组。
        // 每行和：10, 26, 42

        int[][] arr = getArray();           // ① 从数据仓库拿二维数组
        int[] arr2 = sumRows(arr);          // ② 交给计算工厂求每行和

        System.out.print("每行和：");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + "\t");
        }
    }

    // ========== 数据仓库：存放二维数组 ==========
    public static int[][] getArray() {
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        return arr;
    }

    // ========== 计算工厂：求每行和，返回结果数组 arr2 ==========
    public static int[] sumRows(int[][] arr) {
        int[] arr2 = new int[arr.length];   // 创建结果数组
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
            arr2[i] = sum;
        }
        return arr2;
    }
}