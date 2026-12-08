package practice.orm;

public class OrmDemo {
        public static void main(String[] args){
            System.out.println(SimpleOrm.createTable(User.class,"t_user"));
        }
}
