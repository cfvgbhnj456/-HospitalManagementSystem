package hospital;
public class Patient extends Person implements Billable{
    private String diagnosis="Not assigned";
    private double outstandingBalance=0;
    public Patient(){
        super();
    }
    public Patient(String name, int age, String diagnosis, double balance){
        super(name, age);
        setDiagnosis(diagnosis);
        if(balance>=0 && Double.isFinite(balance)){
            outstandingBalance=balance;
        }
    }
    public String getDiagnosis(){
        return diagnosis;
    }
    public double getOutstandingBalance(){
        return outstandingBalance;
    }
    public boolean setDiagnosis(String diagnosis){
        if(!isText(diagnosis)){
            return false;
        }
        this.diagnosis=diagnosis;
        return true;
    }
    private boolean isAmount(double x){
        if(x>0 && Double.isFinite(x)){
            return true;
        }
        return false;
    }
    @Override
    public boolean addCharge(double amount){
        if(!isAmount(amount) || !Double.isFinite(outstandingBalance+amount)){
            return false;
        }
        outstandingBalance+=amount;
        return true;
    }
    @Override
    public boolean payBill(double amount){
        if(!isAmount(amount) || amount>outstandingBalance){
            return false;
        }
        outstandingBalance-=amount;
        return true;
    }
    @Override
    public void displayInfo(){
        System.out.println("Patient #"+id);
        System.out.println("  Name: "+getName()+", Age: "+getAge());
        System.out.println("  Diagnosis: "+diagnosis);
        System.out.println("  Balance: "+outstandingBalance);
    }
    @Override
    public String toString(){
        String res=super.toString();
        res+=", Diagnosis: "+diagnosis;
        res+=", Balance: "+outstandingBalance;
        return res;
    }
}
