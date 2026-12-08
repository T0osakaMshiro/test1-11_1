package practice.basics;
import java.util.Scanner;

public class SafeDivide  {

    static Scanner sc = new Scanner(System.in);
    public static void main (String[] args){
        int a = sc.nextInt();
        int b = sc.nextInt();
        try{
            System.out.println(divide(a,b));
        }catch (MyException e){

            System.out.println(e.getMessage());
        }finally {
            System.out.print("计算结束\n");
        }


    }

    public static int divide(int a, int b) throws MyException {
        if (b == 0) {
            throw new MyException("除数不能为 0");
        }
        return a / b;
    }

}
    class MyException extends Exception //除数为零属于严重错误，不进行处理方法会不知道返回什么，所以要extends Exception
     {
        public MyException(String msg) {
            super(msg);
    }

}
