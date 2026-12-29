package hospital;
public class Appointment{
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;
    public Appointment(Patient patient, Doctor doctor, String date, String time, String room){
        this.patient=patient;
        this.doctor=doctor;
        details=new AppointmentDetails(date, time, room);
    }
    public void displayInfo(){
        System.out.println("Appointment: "+details);
        System.out.println("  Patient: "+patient);
        System.out.println("  Doctor: "+doctor);
    }
}
