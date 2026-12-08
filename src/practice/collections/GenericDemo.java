package practice.collections;


public class GenericDemo {

    public static void main(String[] args){
        Pair<String,Integer>  pair =new Pair<>("name",18);
        Pair<Integer,String>  pair2 = new Pair<>(20,"time");
        System.out.println(pair);
        System.out.println(pair2);
    }

}
