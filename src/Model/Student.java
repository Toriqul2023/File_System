package Model;

public class Student {
    private String name;
    private String phone;
    private int id;

   public Student(String name,String phone,int id){
        this.name=name;
        this.phone=phone;
        this.id=id;
    }
    public String getName(){
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }
    public int getId(){
        return this.id;
    }

}
