package Method_Study;

public class Method_5 {
    public static void main(String[] args) {
        //定义一个方法用于比较两个长方形的面积大小
        double len1 = 10.4;
        double width1 = 6.2;
        double len2 = 9.8;
        double width2 = 7.2;
        double area1 = Area(len1,width1);
        double area2 = Area(len2,width2);
        if (area1 > area2){
            System.out.println("长方形1的面积比长方形2的面积大");
        } else if (area1 < area2) {
            System.out.println("长方形1的面积比长方形2的面积小");
        }else {
            System.out.println("两个长方形的面积一样大");
        }
    }
    public static double Area(double len,double width){
        double area = len * width;
        return area;
    }
}