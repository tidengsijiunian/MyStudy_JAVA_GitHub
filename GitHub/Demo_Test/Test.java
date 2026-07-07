package Demo_Test;

public class Test {
//            3.测试类中创建2个指定学生对象:
//            a.-学号:20240101，姓名:张三，年龄:19,
//            班级:软件2401班
//            b.-学号:20240102，
//            姓名:李四，年龄:18,班级:软件2401班4.
//            直接打印两个学生对象，输出完整信息
    public static void main(String[] args) {
        Student student = new Student();
        student.sid = 20240101;
        student.name = "张三";
        student.age = 19;
        student.className = "软件2401班";

        Student student1 = new Student(20240102,"李四",18,"软件2401班");

        System.out.println(student);
        System.out.println(student1);
    }
}
