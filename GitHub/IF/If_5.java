package IF;

import java.util.Scanner;

public class If_5 {
    public static void main(String[] args) {
        /*需求:初始最大生命200，
        受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来假设，
        游戏人物不会死亡，最少1点血问:最终游戏人物血量是多少?
         */
        Scanner sc = new Scanner(System.in);
        int maxHp = 200;
        System.out.println("请输入收到的伤害：");
        int x = sc.nextInt();
        while(x < 0){
            //判断输入的伤害是否为正数
            //如果是正数就进行下一步操作
            //如果不是正数就提示用户重新输入
             System.out.println("请输入一个正数：");
                 x = sc.nextInt();
        }
        maxHp = maxHp - x;
        if(maxHp <= 0){
            maxHp = 1;
        }
        System.out.println("当前血量为：" + maxHp);
        System.out.println("请输入恢复的血量：");
        int y = sc.nextInt();
        maxHp = maxHp + y;
        if(maxHp > 200){
            maxHp = 200;
        }
        System.out.println("当前血量为：" + maxHp);
    }
}
