package hospital;
public class Doctor extends Person{
    private String specialization="Not assigned";
    private double salary=0;
    public Doctor(){
        super();
    }
    public Doctor(String name, int age, String specialization, double salary){
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }
    public String getSpecialization(){
        return specialization;
    }
    public double getSalary(){
        return salary;
    }
    public boolean setSpecialization(String specialization){
        if(!isText(specialization)){
            return false;
        }
        this.specialization=specialization;
        return true;
    }
    public boolean setSalary(double salary){
        if(salary<0 || !Double.isFinite(salary)){
            return false;
        }
        this.salary=salary;
        return true;
    }
    @Override
    public void displayInfo(){
        System.out.println("Doctor #"+id);
        System.out.println("  Name: "+getName()+", Age: "+getAge());
        System.out.println("  Specialization: "+specialization);
        System.out.println("  Salary: "+salary);
    }
    @Override
    public String toString(){
        String res=super.toString();
        res+=", Specialization: "+specialization;
        res+=", Salary: "+salary;
        return res;
    }
}
