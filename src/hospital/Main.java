package hospital;
import java.util.Locale;
import java.util.Scanner;
public  class Main{
    static void printPeople(Person arr[], int n){
        for(int i=0; i<n; i++){
            arr[i].displayInfo();
        }
    }
    static int linearSearch(Person arr[], int n, int x){
        for(int i=0; i<n; i++){
            if(arr[i].getId()==x){
                return i;
            }
        }
        return -1;
    }
    static int readInt(Scanner sc){
        int res=-1;
        if(sc.hasNextInt()){
            res=sc.nextInt();
        }
        sc.nextLine();
        return res;
    }
    static double readDouble(Scanner sc){
        double res=-1;
        if(sc.hasNextDouble()){
            res=sc.nextDouble();
        }
        sc.nextLine();
        return res;
    }
    static void findPerson(Person arr[], Scanner sc){
        System.out.print("ID: ");
        int i=linearSearch(arr, arr.length, readInt(sc));
        if(i==-1){
            System.out.println("Error: person not found");
        }
        else{
            arr[i].displayInfo();
        }
    }
    static void changeBalance(Patient arr[], Scanner sc, boolean isCharge){
        System.out.print("Patient ID: ");
        int i=linearSearch(arr, arr.length, readInt(sc));
        if(i==-1){
            System.out.println("Error: patient not found");
            return;
        }
        System.out.print("Amount: ");
        double x=readDouble(sc);
        Billable b=arr[i];
        boolean res;
        if(isCharge){
            res=b.addCharge(x);
        }
        else{
            res=b.payBill(x);
        }
        if(res){
            System.out.println("Success. Balance: "+arr[i].getOutstandingBalance());
        }
        else{
            System.out.println("Error: rejected. Balance: "+arr[i].getOutstandingBalance());
        }
    }
    static void updateDoctor(Doctor arr[], Scanner sc){
        System.out.print("Doctor ID: ");
        int i=linearSearch(arr, arr.length, readInt(sc));
        if(i==-1){
            System.out.println("Error: doctor not found");
            return;
        }
        System.out.print("New specialization: ");
        if(arr[i].setSpecialization(sc.nextLine())){
            System.out.println("Success: specialization updated");
        }
        else{
            System.out.println("Error: specialization cannot be empty");
        }
    }
    public static void main(String[] args){
        Patient patients[]=new Patient[3];
        patients[0]=new Patient("Arman Nurlanov", 30, "Hypertension", 5000);
        patients[1]=new Patient("Dana Serikova", 25, "Migraine", 3000);
        patients[2]=new Patient();
        patients[2].setName("Timur Aliyev");
        patients[2].setAge(41);
        patients[2].setDiagnosis("Appendicitis");
        patients[2].addCharge(12000);
        Doctor doctors[]=new Doctor[3];
        doctors[0]=new Doctor("Daniyar Akhmetov", 45, "Cardiologist", 600000);
        doctors[1]=new Doctor("Aigerim Sadykova", 38, "Neurologist", 550000);
        doctors[2]=new Doctor();
        doctors[2].setName("Ruslan Kim");
        doctors[2].setAge(50);
        doctors[2].setSpecialization("Surgeon");
        doctors[2].setSalary(700000);
        Department departments[]=new Department[2];
        departments[0]=new Department("Internal Medicine", new Doctor[]{doctors[0], doctors[1]});
        departments[1]=new Department("Surgery", new Doctor[]{doctors[2]});
        Appointment appointments[]=new Appointment[3];
        appointments[0]=new Appointment(patients[0], doctors[0], "12.01.2027", "10:00", "101");
        appointments[1]=new Appointment(patients[1], doctors[1], "13.01.2027", "11:30", "205");
        appointments[2]=new Appointment(patients[2], doctors[2], "14.01.2027", "09:00", "310");
        Person people[]={patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("--- All people (overriding demo) ---");
        printPeople(people, people.length);
        System.out.println("--- Specialization change demo ---");
        appointments[0].displayInfo();
        doctors[0].setSpecialization("Senior Cardiologist");
        appointments[0].displayInfo();
        System.out.println("--- Validation demo ---");
        Doctor test=new Doctor("", 200, "", -1);
        System.out.println(test);
        doctors[1].setAge(-5);
        System.out.println("Age after setAge(-5): "+doctors[1].getAge());
        Scanner sc=new Scanner(System.in);
        sc.useLocale(Locale.US);
        int x=-1;
        while(x!=0){
            System.out.println("--- MENU ---");
            System.out.println("1 - All patients");
            System.out.println("2 - All doctors");
            System.out.println("3 - Departments");
            System.out.println("4 - Appointments");
            System.out.println("5 - Find person by ID");
            System.out.println("6 - Add patient charge");
            System.out.println("7 - Pay patient bill");
            System.out.println("8 - Update doctor specialization");
            System.out.println("0 - Exit");
            System.out.print("Choose: ");
            x=readInt(sc);
            switch(x){
                case 1:
                    printPeople(patients, patients.length);
                    break;
                case 2:
                    printPeople(doctors, doctors.length);
                    break;
                case 3:
                    for(int i=0; i<departments.length; i++){
                        departments[i].displayInfo();
                    }
                    break;
                case 4:
                    for(int i=0; i<appointments.length; i++){
                        appointments[i].displayInfo();
                    }
                    break;
                case 5:
                    findPerson(people, sc);
                    break;
                case 6:
                    changeBalance(patients, sc, true);
                    break;
                case 7:
                    changeBalance(patients, sc, false);
                    break;
                case 8:
                    updateDoctor(doctors, sc);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option");
            }
        }
    }
}
