package hospital;
public class Department{
    private String name="Unknown";
    private Doctor doctors[];
    public Department(String name, Doctor doctors[]){
        if(Person.isText(name)){
            this.name=name;
        }
        this.doctors=doctors;
    }
    public String getName(){
        return name;
    }
    public void displayInfo(){
        System.out.println("Department: "+name);
        for(int i=0; i<doctors.length; i++){
            System.out.println("  "+doctors[i]);
        }
    }
}
