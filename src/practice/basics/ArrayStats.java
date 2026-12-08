package practice.basics;

import java.util.ArrayList;
import java.util.Scanner;
public class ArrayStats {
    static  Scanner sc = new Scanner(System.in);
    public static  void main(String[] args) {
        int n = sc.nextInt();
        if( n <= 0)
            System.out.println("错误");
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        //平均
        int num =0;
        for(int i = 0;i < n;i++ ){
            num+=list.get(i);
        }
        double avarage = (double)num/n;
        System.out.printf("%.1f\n",avarage);
        //最大最小
        int max = list.get(0);
        int min = list.get(0);
        for(int i = 1 ;i < n;i++){
            if (max < list.get(i)){
                max = list.get(i);
            }
            if (min > list.get(i)){
                min = list.get(i);
            }
            }
        System.out.println("max:"+max);
        System.out.println("min:"+min);
        //等级
        int[] count  = new int[6];
        for(int i = 0;i < n;i++)
        {
            if(list.get(i)>=90){
                count[1]++;
            }else if(list.get(i)>=80){
                count[2]++;
            }else if(list.get(i)>=70){
                count[3]++;
            }else if(list.get(i)>=60){
                count[4]++;
            }else{
                count[5]++;
            }
        }
        for(int i =1;i < 6; i++){
            System.out.printf("%d级的学生有%d\n",i,count[i]);
        }
    }
}

