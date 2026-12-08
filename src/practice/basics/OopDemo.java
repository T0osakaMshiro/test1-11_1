package practice.basics;

import java.util.Scanner;

public class OopDemo {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Student stu1 = new Student("jack",35);
        Student stu2 = new Student("bob",90);
        System.out.print(stu1.getLevel()+"\n");
        System.out.print(stu2.getLevel()+"\n");
        stu1.setGrade(sc.nextInt());
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        //输出平均数
        int num = 0;
        for (int n1 = 0; n1 < n; n1++) {
            num += a[n1];
        }
        double avrage = (double) num / n;
        System.out.printf("%.1f\n", avrage);
        //输出最高最低分
        for (int n1 = 0; n1 < n; n1++) {
            for (int n2 = 0; n2 < n && n2 != n1; n2++) {
                if (a[n2] > a[n1]) {
                    int c;
                    c = a[n2];
                    a[n2] = a[n1];
                    a[n1] = c;
                }
            }
        }
        System.out.println("最高分是" + a[n - 1]);
        System.out.println("最低分是" + a[0]);
        int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0;
        for (int n0 = 0; n0 < n; n0++) {
            if(a[n0]>=90){
                count5++;
            } else if (a[n0]>=80) {
                count4++;
            } else if (a[n0]>=70) {
                count3++;
            } else if (a[n0]>=60) {
                count2++;
            } else{
                count1++;
            }
        }
        System.out.println(count1);
        System.out.println(count2);
        System.out.println(count3);
        System.out.println(count4);
        System.out.println(count5);

        Person p = new Student("jack", 35);   // 父类引用指向子类对象
        p.introduce();                        // 调用父类方法
        p.study();                            // 调用子类实现的抽象方法

        Gradable g = new Student("bob", 90);
        System.out.println(g.getLevel());
    }

}
 class  Student extends Person implements Gradable{
    private int grade ;
    public Student(String name,int grade){
        super(name);
        this.grade = grade;
     }

     @Override
     void introduce() {
         System.out.println("im:"+name);
     }

     @Override
     void study() {
         System.out.println("study");
     }

     public char getLevel() {
        if(grade>=90){
            return 'A';
        } else if (grade>=80) {
           return 'B';
        } else if (grade>=70) {
            return 'C';
        } else if (grade>=60) {
            return 'D';
        } else{
            return 'E';
        }
    }
    public String getName(){
        return this.name;
    }
    public int getGrade(){
        return this.grade;
    }
    public void setName(String newname){
        name = newname;
    }
    public void setGrade(int newgrade){
        if(newgrade<0||newgrade>100){
            System.out.println("成绩不合法");
        }else {
            grade = newgrade;
        }

    }



}
    abstract class Person{
        protected  String name;
        Person(String name){
            this.name = name;
        }
        abstract void study();
        abstract void introduce();
    }
interface Gradable {
    char getLevel();
}

