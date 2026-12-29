package hospital;
public class Person{
    protected int id;
    private String name="Unknown";
    private int age=0;
    private static int idGenerator=1;
    public Person(){
        id=idGenerator;
        idGenerator++;
    }
    public Person(String name, int age){
        this();
        setName(name);
        setAge(age);
    }
    static boolean isText(String s){
        if(s==null || s.isBlank()){
            return false;
        }
        return true;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public boolean setName(String name){
        if(!isText(name)){
            return false;
        }
        this.name=name;
        return true;
    }
    public boolean setAge(int age){
        if(age<0 || age>120){
            return false;
        }
        this.age=age;
        return true;
    }
    public void displayInfo(){
        System.out.println(toString());
    }
    @Override
    public String toString(){
        String res="ID: "+id;
        res+=", Name: "+name;
        res+=", Age: "+age;
        return res;
    }
}
