package while_study;

public class While_2 {
    public static void main(String[] args) {
//        假设你在银行投资了100000元，
//        银行给出的复利是1.7%，
//        问多少年后能实现本金翻倍?
        double price = 100000;//本金
        double fuli = 0.017;//复利
        double i = price * 2;//翻倍后的价格
        int n = 0;//计数多少年
        while(price < i){
            price = price * (1 + fuli);
            n++;
        }
        System.out.println("需要" + n + "年才能让本金翻倍");
    }
}
