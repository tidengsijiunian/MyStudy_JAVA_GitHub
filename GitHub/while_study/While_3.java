package while_study;

public class While_3 {
    public static void main(String[] args) {
//        需求:世界最高山峰珠穆朗玛峰高度是:8848.86米=8848860毫米，
//        假如我有一张足够大的纸，它的厚度是0.1毫米。
//        请问:该纸张折叠多少次，可以折成珠穆朗玛峰的高度?
        int max = 8848860, num = 0;  // 设置目标高度和计数器
        double d = 0.1;              // 纸张初始厚度
        while(d < max){              // 当纸张还不够高时
            d *= 2;                  // 对折一次（厚度翻倍）
            num++;                   // 计数器加1
        }
        System.out.println("折叠了" + num + "次");
    }
}
