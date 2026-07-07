package Break_Study;
import java.util.Scanner;
public class Break_1 {
    public static void main(String[] args) {
//        需求:初始最大生命200，
//        受到x点伤害，技能恢复Y点血，
//        x和Y由键盘录入而来假设，游戏人物不会死亡，
//        最少1点血问:最终游戏人物血量是多少?
//        要考虑的情况:键盘录入必须大于0，否则需要重新输入
        Scanner hurt = new Scanner(System.in);
        int max = 200,x = 0,y = 0;

        //受到伤害
        while (true) {
            System.out.println("请输入受到的伤害：");
            x = hurt.nextInt();
            if (x >= 1) {
                break;
            } else {
                System.out.println("请输入正数");
            }
            }
        if(x >= 200){
            System.out.println("我操！狗策划亲儿子吧,暴击这么狠");
            System.out.println("口吐鲜血.gif");
        }
        //计算当前血量
        max = max - x;
        //角色不会死亡，血量最少为1
        if(max <= 0){
            max = 1;
        }
        //技能恢复血量,恢复的血量不能为负数
        while (true){
            System.out.println("请输入技能恢复的血量");
            y = hurt.nextInt();
            if(y >= 1){
                break;
            }else{
                System.out.println("请输入正数");
            }
            }
        if(y >= 200){
            System.out.println("刚被哈基峰扎了六针,来,跟我的满改M7说去吧！");
            System.out.println("哈基峰：新年快乐");
        }
        //计算当前血量
        max = max + y;
        //最大血量为200
        if(max > 200){
            max = 200;
        }
        System.out.println("当前角色血量为："+max);
        System.out.println("我从地狱回来了！我满血了！再战八百回合！");
    }
}