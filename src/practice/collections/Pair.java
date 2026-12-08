package practice.collections;

public class Pair<A,B> {
        private final A a;
        private final B b;
    public  Pair(A key, B value){
            this.a = key;
            this.b = value;
    }
    public  A  getKey(){
            return this.a;
    }
    public  B getValue(){
            return this.b;
    }
    @Override
    public   String toString(){
        return "(" + a + ", " + b + ")";
    }
}
