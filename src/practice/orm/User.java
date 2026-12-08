package practice.orm;

public class User {
    public User(int id,String name,int age){
        this.id =id;
        this.age =age;
        this.name=name;
    }
    @Column(name = "id", type = "INT")
    private  int id;

    @Column(name = "name",type = "VARCHAR", length = 64)
    private String name;

    @Column(name = "age",type = "INT")
    private  int age;


    private String remark;
}