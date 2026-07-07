package Demo_Test;

public class Student {
//    题1:学生个人信息录入
//    题目需求:
//            1.学号sid、姓名name、年龄age、所在班级className定义学生类Student，
//            私有成员变量:学号sid、姓名name、年龄age、所在班级className;
//            规范封装所有成员变量2.按照Java封装规范:提供无参构造、全参构造方法，
//            所有属性get/set方法，
//            重写toString0方法打印完整学生信息

    public int sid;
    public String name;
    public int age;
    public String className;
//无参构造
    public Student() {
    }
//全参构造

    public Student(int sid, String name, int age, String className) {
        this.sid = sid;
        this.name = name;
        this.age = age;
        this.className = className;
    }

    //封装
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }
    //重写

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", sid=" + sid +
                ", name='" + name + '\'' +
                ", className='" + className + '\'' +
                '}';
    }
}


